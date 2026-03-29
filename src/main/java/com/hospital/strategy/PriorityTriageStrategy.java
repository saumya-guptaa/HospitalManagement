package com.hospital.strategy;

import com.hospital.model.Patient;

/**
 * Orders patients by clinical priority first, then FIFO by arrival sequence.
 */
public class PriorityTriageStrategy implements TriageStrategy {

    @Override
    public int compare(Patient a, Patient b) {
        int priorityCmp = Integer.compare(a.getPriority().getLevel(), b.getPriority().getLevel());
        if (priorityCmp != 0) {
            return priorityCmp;
        }
        return Long.compare(a.getSequenceNumber(), b.getSequenceNumber());
    }
}
