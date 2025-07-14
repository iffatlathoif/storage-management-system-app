package com.iffat.enigma.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PagingResponse {
	private Integer count;
	private Integer totalPage;
	private Integer page;
	private Integer size;
}
