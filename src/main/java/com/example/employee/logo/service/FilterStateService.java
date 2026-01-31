package com.example.employee.logo.service;


import com.example.employee.logo.dto.FilterStateDto;
import com.example.employee.logo.repository.FilterStateRepository;
import com.example.employee.logo.entity.FilterState;
import org.springframework.stereotype.Service;
import lombok.*;
import java.util.List;
import java.util.Map;


@Service
@Data
@RequiredArgsConstructor


public class FilterStateService {
    private final FilterStateRepository filterStateRepository;

    //getFilterData
    public List<FilterStateDto> getFilterData(){
        List<FilterState> list = filterStateRepository.findAll();

        return list.stream()
                .map(e-> new FilterStateDto(
                        e.getId(),
                        e.getFilterState()
                ))
                .toList();


    }



//convert entity to dto
public FilterStateDto saveFilterState(FilterStateDto dto) {
    FilterState existing = filterStateRepository.findFirstByOrderByIdAsc();
    FilterState entity = existing != null ? existing : new FilterState();

    // store everything in the map
    Map<String, Object> combined = dto.getFilterState(); // contains filterState + sortState
    entity.setFilterState(combined);

    FilterState saved = filterStateRepository.save(entity);

    return new FilterStateDto(saved.getId(), saved.getFilterState());
}

}

