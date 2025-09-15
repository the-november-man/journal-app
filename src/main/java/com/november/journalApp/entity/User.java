package com.november.journalApp.entity;

import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    private ObjectId id;
    @Indexed(unique = true)
    @NonNull
    private String username;
    private String email;
    private boolean sentimentAnalysis;
    private String city;
    @NonNull
    private String password;
    @DBRef
    @Builder.Default //When you use Lombok’s @Builder, it bypasses that field initialization and sets journalEntries to null unless you explicitly provide a value in the builder.
    private List<JournalEntry> journalEntries = new ArrayList<>();
    private List<String> roles;

}
