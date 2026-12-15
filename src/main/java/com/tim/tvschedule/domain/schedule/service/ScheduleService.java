package com.tim.tvschedule.domain.schedule.service;

import com.tim.tvschedule.domain.schedule.model.Schedule;
import com.tim.tvschedule.domain.schedule.repository.ScheduleRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    public ScheduleService(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    public Optional<Schedule> getSchedule() {
        return scheduleRepository.findAll()
                .stream()
                .findFirst();
    }

//    public Schedule getSchedules(int i) {
//        return scheduleRepository.findAll().getFirst();
//    }

//    public List<Program> createSchedule(String prompt) {
//        LocalDate startOfWeek = LocalDate.now()
//                .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
//
//        // take the prompt and search movies
//        // for the week, get a list of movies (7) and list of tv shows (14) that match the brief
//        // assign each to a day
//        // generate a description for the week from the prompt and movies. Max 3 lines and use the programmes to tell a story
//
//        List<Program> tvShows = new ArrayList<>(2);
//
//        List<ScheduleEntry> dailyLineUps = new ArrayList<>();
//
//        LocalDate dateCounter = startOfWeek;
//
////        for (int i = 0; i < 7; i++) {
////            String movieId = movies.get(i).getId();
////            List<String> movieIds = new ArrayList<>();
////            movieIds.add(movieId);
////
////            ScheduleEntry lineup = new ScheduleEntry(
////                    startOfWeek.plusDays(i),
////                    movieIds,
////                    null);
////        }
//
//        Schedule newEntry = new Schedule(
//          new ObjectId(),
//          startOfWeek,
//          prompt,
//          null,
//        null,
//                Instant.now(),
//                Instant.now()
//        );
//
//        return movies;
//    }
}