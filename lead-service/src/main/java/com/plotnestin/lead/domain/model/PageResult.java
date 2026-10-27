
package com.plotnestin.lead.domain.model;

import java.util.List;

// Ek page ka data: page 0 se shuru hota hai
public record PageResult<T>(List<T> items, int page, int size, long totalItems, int totalPages) {
}
