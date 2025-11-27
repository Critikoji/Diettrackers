package com.team26.diettracker.Controller;

//import com.team26.diettracker.Dto.DiaryEntryRequest;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.team26.diettracker.Dto.DiaryEntryRequest;
import com.team26.diettracker.Model.DiaryEntryModel;
import com.team26.diettracker.Repositories.DiaryEntryRepository;
import com.team26.diettracker.Utility.ApiResponse;

@RestController
@RequestMapping("/api/diaryentry")
public class DiaryEntryController{
    private final DiaryEntryRepository diaryEntryRepository;

    public DiaryEntryController(){
        this.diaryEntryRepository = new DiaryEntryRepository();
    }

    // add a diary entry
    @PostMapping("/add")
    public ApiResponse<DiaryEntryModel> addEntry(@RequestBody DiaryEntryRequest req){ 
        try{
            DiaryEntryModel entry = diaryEntryRepository.addEntry(req);
            return entry != null ? new ApiResponse<>(true, "Diary entry added", entry) : new ApiResponse<>(false, "failed to add diary entry", null);
        } catch (Exception e){
            return new ApiResponse<>(false, "error: " + e.getMessage(), null);
        }
    }

    // get all entries for the user
    @GetMapping("/user/{userid}")
    public ApiResponse<List<DiaryEntryModel>> getEntriesByUser(@PathVariable int userid){
        try{
            List<DiaryEntryModel> list = diaryEntryRepository.getEntriesByUser(userid);
            return new ApiResponse<>(true, "entries retrieved", list);
        } catch (Exception e){
            return new ApiResponse<>(false, "error: "+e.getMessage());
        }
    }

    // delete an entry
    @DeleteMapping("/{entryId}")
    public ApiResponse<Void> deleteEntry(@PathVariable int entryId){
        try{
            boolean success = diaryEntryRepository.deleteDiaryEntry(entryId);
            return success ? new ApiResponse<>(true,"entry deleted") : new ApiResponse<>(false,"failed to delete the entry");

        } catch (Exception e){
            return new ApiResponse<>(false, "Error: " + e.getMessage());
        }
    }
}