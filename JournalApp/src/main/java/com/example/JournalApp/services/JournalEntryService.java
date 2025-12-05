package com.example.JournalApp.services;


import com.example.JournalApp.entities.JournalEntry;
import com.example.JournalApp.repositories.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {


    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public JournalEntry createEntry(JournalEntry myEntry){


        journalEntryRepository.save(myEntry);

        return myEntry;
    }

    public List<JournalEntry> getAll(){

        return journalEntryRepository.findAll();
    }

    public JournalEntry findById(ObjectId myId){

        return journalEntryRepository.findById(myId).orElseThrow(null);
    }

    public boolean deleteById(ObjectId myId){

         journalEntryRepository.deleteById(myId);

         return true;


    }


}
