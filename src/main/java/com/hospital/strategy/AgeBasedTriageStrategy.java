package com.hospital.strategy;

import com.hospital.model.Patient;

/**
 * Alternative strategy that prioritises elderly patients first,
 * demonstrating the pluggability of the Strategy pattern.
 */
public class AgeBasedTriageStrategy implements TriageStrategy {

    @Override
    public int compare(Patient a, Patient b) {
        int ageCmp = Integer.compare(b.getAge(), a.getAge());
        if (ageCmp != 0) {
            return ageCmp;
        }
        return Long.compare(a.getSequenceNumber(), b.getSequenceNumber());
    }
}
