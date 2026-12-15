package com.tim.tvschedule.domain.program.service;

import com.tim.tvschedule.domain.program.model.MediaType;
import com.tim.tvschedule.domain.program.model.Program;
import com.tim.tvschedule.domain.program.repository.ProgramRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgramService {

    private final ProgramRepository programRepository;

    public ProgramService(ProgramRepository programRepository) {
        this.programRepository = programRepository;
    }

    public List<Program> findPrograms(MediaType type) {
        if (type == null) {
            return programRepository.findAll();
        }

        return programRepository.findByType(type);
    }



    public List<Program> findProgramsByTitle(String title) {
        return programRepository.findByTitle(title);
    }

    public Program findProgramById(String id) {
        return programRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Program not found: " + id));
    }

    public void deleteProgram(String id) {
        findProgramById(id);
        programRepository.deleteById(id);
    }
}
