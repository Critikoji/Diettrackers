package com.team26.diettracker.DatabaseTests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.team26.diettracker.Repositories.DiaryEntryRepository;
//if you've just added a diary entry then you can use this file to see if your entry has been included in the database
public class DiaryEntryTest {

    private DiaryEntryRepository diaryEntryRepository;

    @BeforeEach
    public void setUp() {
        diaryEntryRepository = new DiaryEntryRepository();
    }

     @Test //run this only
    //displays the existing tables in the database! 
    public void ShowDiaryEntry(){
        ShowTable.printTable("diaryentry");
    }

/*Methods to try 
    @Test
    public void AddDiaryEntry() {
        DiaryEntryModel entry = new DiaryEntryModel();
        entry.setUserId(1);
        entry.setFoodId(1);
        entry.setMealType("Breakfast");
        entry.setQuantity(2);
        entry.setEntryDate(LocalDate.now());
        entry.setWaterIntakeMl(500);

        boolean added = diaryEntryRepository.addEntry(entry);
        assertTrue(added, "Diary entry should be added successfully");

        List<DiaryEntryModel> entries = diaryEntryRepository.getEntriesByUser(entry.getUserId());
        assertNotNull(entries);
        assertTrue(entries.stream().anyMatch(e -> "Breakfast".equals(e.getMealType()) && e.getQuantity() == 2));
    }


    @Test
    public void testDeleteDiaryEntry() {
        DiaryEntryModel entry = new DiaryEntryModel();
        entry.setUserId(1);
        entry.setFoodId(1);
        entry.setMealType("Lunch");
        entry.setQuantity(1);
        entry.setEntryDate(LocalDate.now());
        entry.setWaterIntakeMl(300);

        boolean added = diaryEntryRepository.addEntry(entry);
        assertTrue(added, "Diary entry should be added successfully");

        List<DiaryEntryModel> entries = diaryEntryRepository.getEntriesByUser(entry.getUserId());
        assertFalse(entries.isEmpty());

        int entryId = entries.get(0).getEntryId();

        boolean deleted = diaryEntryRepository.deleteDiaryEntry(entryId);
        assertTrue(deleted, "Diary entry should be deleted successfully");
    }
        */
}
