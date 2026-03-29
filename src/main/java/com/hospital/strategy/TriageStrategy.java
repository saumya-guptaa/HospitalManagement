package com.hospital.strategy;

import com.hospital.model.Patient;
import java.util.Comparator;

/**
 * <b>Strategy Pattern</b> -- defines a family of triage algorithms.
 * Swap implementations at runtime to change patient ordering
 * (e.g. priority-first, age-first, arrival-order, etc.).
 */
public interface TriageStrategy extends Comparator<Patient> {
}
