package com.ermsystem.erm.TestResult;

import com.ermsystem.erm.dto.CreateTestResultRequest;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-08T06:02:06+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class TestResultMapperImpl implements TestResultMapper {

    @Override
    public TestResultDTO toDTO(TestResult entity) {
        if ( entity == null ) {
            return null;
        }

        TestResultDTO testResultDTO = new TestResultDTO();

        testResultDTO.setAttachments( mapAttachmentList( entity.getAttachments() ) );
        testResultDTO.setId( entity.getId() );
        testResultDTO.setMrn( entity.getMrn() );
        testResultDTO.setPatientName( entity.getPatientName() );
        testResultDTO.setPatientAge( entity.getPatientAge() );
        testResultDTO.setTestName( entity.getTestName() );
        testResultDTO.setTestCategory( entity.getTestCategory() );
        testResultDTO.setResult( entity.getResult() );
        testResultDTO.setFlag( entity.getFlag() );
        testResultDTO.setUnits( entity.getUnits() );
        testResultDTO.setNormalRange( entity.getNormalRange() );
        testResultDTO.setTakenBy( entity.getTakenBy() );
        testResultDTO.setSubmittedBy( entity.getSubmittedBy() );
        testResultDTO.setApprovedBy( entity.getApprovedBy() );
        testResultDTO.setRequestedBy( entity.getRequestedBy() );
        testResultDTO.setClinicName( entity.getClinicName() );
        testResultDTO.setPresentDate( entity.getPresentDate() );
        testResultDTO.setRequestedAt( entity.getRequestedAt() );
        testResultDTO.setPerformedAt( entity.getPerformedAt() );
        testResultDTO.setSubmittedAt( entity.getSubmittedAt() );
        testResultDTO.setApprovedAt( entity.getApprovedAt() );
        testResultDTO.setStatus( entity.getStatus() );
        testResultDTO.setLabReference( entity.getLabReference() );

        return testResultDTO;
    }

    @Override
    public TestResult toEntity(CreateTestResultRequest req) {
        if ( req == null ) {
            return null;
        }

        TestResult.TestResultBuilder testResult = TestResult.builder();

        testResult.mrn( req.getMrn() );
        testResult.patientName( req.getPatientName() );
        testResult.patientAge( req.getPatientAge() );
        testResult.testName( req.getTestName() );
        testResult.testCategory( req.getTestCategory() );
        testResult.result( req.getResult() );
        testResult.flag( req.getFlag() );
        testResult.units( req.getUnits() );
        testResult.normalRange( req.getNormalRange() );
        testResult.takenBy( req.getTakenBy() );
        testResult.submittedBy( req.getSubmittedBy() );
        testResult.approvedBy( req.getApprovedBy() );
        testResult.requestedBy( req.getRequestedBy() );
        testResult.clinicName( req.getClinicName() );
        testResult.presentDate( req.getPresentDate() );
        testResult.requestedAt( req.getRequestedAt() );
        testResult.performedAt( req.getPerformedAt() );
        testResult.submittedAt( req.getSubmittedAt() );
        testResult.approvedAt( req.getApprovedAt() );
        testResult.status( req.getStatus() );
        testResult.labReference( req.getLabReference() );

        return testResult.build();
    }
}
