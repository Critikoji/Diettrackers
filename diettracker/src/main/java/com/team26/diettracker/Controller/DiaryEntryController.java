package com.team26.diettracker.Controller;

//import com.team26.diettracker.Dto.DiaryEntryRequest;
import com.team26.diettracker.Model.DiaryEntryModel;
import com.team26.diettracker.Repositories.DiaryEntryRepository;
import com.team26.diettracker.Utility.ApiResponse;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/diaryentry")
public class DiaryEntryController{
    private final DiaryEntryRepository diaryEntryRepository;

    public DiaryEntryController(){
        this.diaryEntryRepository = new DiaryEntryRepository();
    }

    // add a diary entry
    @PostMapping("/add")
    public ApiResponse<Void> addEntry(@RequestBody DiaryEntryModel req){
        try{
            boolean success = diaryEntryRepository.addEntry(req);
            return success ? new ApiResponse<>(true, "Diary entry added") : new ApiResponse<>(false, "failed to add diary entry");
        } catch (Exception e){
            return new ApiResponse<>(false, "error: " + e.getMessage());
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