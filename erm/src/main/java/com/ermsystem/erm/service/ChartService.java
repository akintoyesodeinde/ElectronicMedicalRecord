package com.ermsystem.erm.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * ChartService: produces multi-series vitals trend PNG and thumbnails.
 * Uses XChart (org.knowm.xchart).
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ChartService {
//
//    private final VitalsRepository vitalsRepository;
//
//    private final Path chartsDir = Path.of("generated/charts");
//
//    private final Map<String, CacheEntry> recentCache = new ConcurrentHashMap<>();
//    private final long cacheTtlSeconds = 60L; // 1 minute cache
//
//    public enum SeriesType {
//        TEMPERATURE,
//        PULSE,
//        SYSTOLIC_BP,
//        DIASTOLIC_BP,
//        RESPIRATORY_RATE,
//        SPO2
//    }
//
//    private static record CacheEntry(String filePath, long createdAtEpochSec) {}
//
//    public record ChartResult(Path fullPath, Path thumbnailPath) {}
//
//    /**
//     * Generates multi-series chart PNG for MRN and returns file paths (full + thumbnail).
//     * If `seriesSet` is null or empty -> all series are included.
//     */
//    public ChartResult generateVitalsMultiSeriesChart(String mrn, Set<SeriesType> seriesSet) throws IOException {
//        if (seriesSet == null || seriesSet.isEmpty()) {
//            seriesSet = EnumSet.allOf(SeriesType.class);
//        }
//
//        String seriesKey = seriesSet.stream().map(Enum::name).sorted().collect(Collectors.joining(","));
//        String cacheKey = mrn + ":" + seriesKey;
//
//        long now = System.currentTimeMillis() / 1000L;
//        CacheEntry cached = recentCache.get(cacheKey);
//        if (cached != null && (now - cached.createdAtEpochSec()) < cacheTtlSeconds) {
//            Path p = Path.of(cached.filePath());
//            if (Files.exists(p)) {
//                log.debug("Using cached chart for key {}", cacheKey);
//                return new ChartResult(p, thumbnailPathFor(p));
//            } else {
//                recentCache.remove(cacheKey);
//            }
//        }
//
//        Files.createDirectories(chartsDir);
//
//        List<Vitals> all = vitalsRepository.findAllByMrnOrderByRecordedAtAsc(mrn);
//        if (all.isEmpty()) {
//            throw new IllegalArgumentException("No vitals for MRN: " + mrn);
//        }
//
//        DateTimeFormatter labelFmt = DateTimeFormatter.ofPattern("dd-MMM HH:mm");
//        List<String> xLabels = all.stream().map(v -> v.getRecordedAt().format(labelFmt)).toList();
//
//        double[] x = new double[all.size()];
//        for (int i = 0; i < all.size(); i++) x[i] = i;
//
//        // helpers to extract numeric series (return Double[], null for non-parsable)
//        java.util.function.Function<java.util.function.Function<Vitals,String>, Double[]> seriesBuilder =
//                extractor -> {
//                    Double[] arr = new Double[all.size()];
//                    for (int i = 0; i < all.size(); i++) {
//                        String s = extractor.apply(all.get(i));
//                        if (s == null) arr[i] = null;
//                        else {
//                            try {
//                                String cleaned = s.replace("%", "").replace("°C", "").trim();
//                                arr[i] = Double.parseDouble(cleaned);
//                            } catch (Exception ex) {
//                                arr[i] = null;
//                            }
//                        }
//                    }
//                    return arr;
//                };
//
//        Map<SeriesType, Double[]> seriesMap = new LinkedHashMap<>();
//        if (seriesSet.contains(SeriesType.TEMPERATURE)) {
//            seriesMap.put(SeriesType.TEMPERATURE, seriesBuilder.apply(Vitals::getTemperature));
//        }
//        if (seriesSet.contains(SeriesType.PULSE)) {
//            // prefer heartRate, fallback to pulse
//            seriesMap.put(SeriesType.PULSE, seriesBuilder.apply(v -> v.getHeartRate() != null ? v.getHeartRate() : v.getPulse()));
//        }
//        if (seriesSet.contains(SeriesType.SYSTOLIC_BP)) {
//            seriesMap.put(SeriesType.SYSTOLIC_BP, seriesBuilder.apply(v -> {
//                if (v.getSystolicBloodPressure() != null) return v.getSystolicBloodPressure().toString();
//                // try parse bloodPressure like "120/80"
//                if (v.getBloodPressure() != null && v.getBloodPressure().contains("/")) return v.getBloodPressure().split("/")[0];
//                return null;
//            }));
//        }
//        if (seriesSet.contains(SeriesType.DIASTOLIC_BP)) {
//            seriesMap.put(SeriesType.DIASTOLIC_BP, seriesBuilder.apply(v -> {
//                if (v.getDiastolicBloodPressure() != null) return v.getDiastolicBloodPressure().toString();
//                if (v.getBloodPressure() != null && v.getBloodPressure().contains("/")) {
//                    String[] parts = v.getBloodPressure().split("/");
//                    return parts.length > 1 ? parts[1] : null;
//                }
//                return null;
//            }));
//        }
//        if (seriesSet.contains(SeriesType.RESPIRATORY_RATE)) {
//            seriesMap.put(SeriesType.RESPIRATORY_RATE, seriesBuilder.apply(Vitals::getRespiratoryRate));
//        }
//        if (seriesSet.contains(SeriesType.SPO2)) {
//            seriesMap.put(SeriesType.SPO2, seriesBuilder.apply(Vitals::getSpO2));
//        }
//
//        XYChart chart = new XYChartBuilder().width(1400).height(600).title("Vitals Trends - " + mrn).xAxisTitle("Time").yAxisTitle("Value").build();
//        XYStyler styler = chart.getStyler();
//        styler.setLegendVisible(true);
//        styler.setMarkerSize(6);
//        styler.setDefaultSeriesRenderStyle(org.knowm.xchart.XYSeries.XYSeriesRenderStyle.Line);
//        styler.setPlotGridLinesVisible(true);
//        styler.setAxisTitlesVisible(true);
//        styler.setChartTitlePadding(10);
//        styler.setXAxisLabelRotation(45);
//
//        Color[] palette = new Color[] {
//                new Color(220, 50, 47),   // red (temp)
//                new Color(38, 139, 210),  // blue (pulse)
//                new Color(42, 161, 152),  // teal (sys)
//                new Color(133, 153, 0),   // green (dia)
//                new Color(181, 137, 0),   // yellow (rr)
//                new Color(108, 113, 196)  // purple (spo2)
//        };
//
//        int paletteIndex = 0;
//        for (Map.Entry<SeriesType, Double[]> e : seriesMap.entrySet()) {
//            Double[] y = e.getValue();
//            boolean hasAny = Arrays.stream(y).anyMatch(Objects::nonNull);
//            if (!hasAny) continue; // skip if no numeric data
//
//            double[] yNumeric = new double[y.length];
//            for (int i = 0; i < y.length; i++) yNumeric[i] = y[i] == null ? Double.NaN : y[i];
//
//            String label = niceLabelFor(e.getKey());
//            var series = chart.addSeries(label, x, yNumeric);
//            series.setMarker(SeriesMarkers.NONE);
//            series.setLineColor(palette[paletteIndex % palette.length]);
//            series.setMarkerColor(palette[paletteIndex % palette.length]);
//            paletteIndex++;
//        }
//
//        // Custom tick labels
//        chart.setCustomXAxisTickLabelsFormatter(v -> {
//            int idx = (int) Math.round(v.doubleValue());
//            return (idx >= 0 && idx < xLabels.size()) ? xLabels.get(idx) : "";
//        });
//
//        String filename = "vitals_trend_" + mrn + "_" + System.currentTimeMillis() + ".png";
//        Path out = chartsDir.resolve(filename);
//        BitmapEncoder.saveBitmap(chart, out.toString(), BitmapEncoder.BitmapFormat.PNG);
//
//        Path thumbnail = createThumbnail(out);
//
//        recentCache.put(cacheKey, new CacheEntry(out.toAbsolutePath().toString(), now));
//
//        return new ChartResult(out, thumbnail);
//    }
//
//    private String niceLabelFor(SeriesType type) {
//        return switch (type) {
//            case TEMPERATURE -> "Temperature (°C)";
//            case PULSE -> "Pulse (bpm)";
//            case SYSTOLIC_BP -> "Systolic BP (mmHg)";
//            case DIASTOLIC_BP -> "Diastolic BP (mmHg)";
//            case RESPIRATORY_RATE -> "Respiratory Rate (/min)";
//            case SPO2 -> "SpO₂ (%)";
//        };
//    }
//
//    private Path createThumbnail(Path imagePath) throws IOException {
//        BufferedImage img = ImageIO.read(imagePath.toFile());
//        int thumbW = 480;
//        int thumbH = (img.getHeight() * thumbW) / img.getWidth();
//        BufferedImage thumb = new BufferedImage(thumbW, thumbH, BufferedImage.TYPE_INT_ARGB);
//        Graphics2D g2d = thumb.createGraphics();
//        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
//        g2d.drawImage(img, 0, 0, thumbW, thumbH, null);
//        g2d.dispose();
//        Path thumbPath = thumbnailPathFor(imagePath);
//        ImageIO.write(thumb, "png", thumbPath.toFile());
//        return thumbPath;
//    }

//    private Path thumbnailPathFor(Path p) {
//        String name = p.getFileName().toString();
//        return p.getParent().resolve("thumb_" + name);
//    }
}
