package com.example.JournalApp.controller;


import com.example.JournalApp.entities.JournalEntry;
import com.example.JournalApp.repositories.JournalEntryRepository;
import com.example.JournalApp.services.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/journal_entries")
public class JournalEntryController {



    @Autowired
    private JournalEntryService journalEntryService;


    @GetMapping()
    public List<JournalEntry> getAll(){

        return journalEntryService.getAll();
    }

    @PostMapping()
    public JournalEntry createEntry(@RequestBody JournalEntry myEntry){

        myEntry.setDate(LocalDateTime.now());

        return journalEntryService.createEntry(myEntry);
    }


    @GetMapping("/id/{myId}")
    public JournalEntry getJournalById(@PathVariable ObjectId myId){

        return journalEntryService.findById(myId);
    }

    @DeleteMapping("/id/{myId}")
    public boolean deleteJournalById(@PathVariable ObjectId myId){

          return journalEntryService.deleteById(myId);


    }

    @PutMapping("/id/{myId}")
    public JournalEntry updateJournalById(@RequestBody JournalEntry newEntry, @PathVariable ObjectId myId){

          JournalEntry old=journalEntryService.findById(myId);

          if(old!=null){

              old.setTitle(newEntry.getTitle() !=null && newEntry.getTitle().equals("")? newEntry.getTitle(): old.getTitle());
              old.setContent(newEntry.getContent() !=null && newEntry.getContent().equals("")? newEntry.getContent(): old.getContent());


          }


          journalEntryService.createEntry(old);

          return old;
    }

}
