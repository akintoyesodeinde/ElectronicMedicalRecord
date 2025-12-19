package com.ermsystem.erm.mapper;

import com.ermsystem.erm.dto.QueueItemDto;
import com.ermsystem.erm.entity.QueueItem;

public final class QueueMapper {
    private QueueMapper() {}

    public static QueueItemDto toDto(QueueItem q) {
        if (q == null) return null;
        return new QueueItemDto(q.getId(), q.getMrn(), q.getClinic(), q.getStatus(), q.getCreatedAt());
    }
}
