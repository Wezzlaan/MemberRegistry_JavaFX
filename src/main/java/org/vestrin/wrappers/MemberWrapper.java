package org.vestrin.wrappers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import javafx.scene.control.Label;
import org.vestrin.entities.Member;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MemberWrapper implements Serializable {

    private List<Member> memberList;
    private final String filePath = "members.json";
    private final ObjectMapper objectMapper = new ObjectMapper();

    public MemberWrapper() {
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        loadFromFile();
    }

    public List<Member> getMemberList(){
        return memberList;
    }

    public void addMember (Member member) {
        memberList.add(member);
        saveToFile();
    }

    private void loadFromFile(){
        try {
            File file = new File(filePath);
            if (file.exists() && file.length() > 0) {
                memberList = objectMapper.readValue(file, new TypeReference<List<Member>>() {});
                System.out.println("Medlemmar lästes in från: [" + file + "].");
            } else {
                memberList = new ArrayList<>();
                saveToFile();
                System.out.println("Ny lista skapad.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void saveToFile() {
        try {
            objectMapper.writeValue(new File(filePath), memberList);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void clear() {
        memberList.clear();
        saveToFile();
    }

    public void setMemberList(List<Member> memberList){
        this.memberList = memberList;
    }
}

