package com.complyarchive.dto;

import com.complyarchive.model.ChannelType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public class CreateMessageRequest {
    @NotNull
    private ChannelType channel;
    @NotBlank
    private String sender;
    @NotBlank
    private String recipient;
    @NotNull
    private Instant timestamp;
    @NotBlank
    private String content;
    @NotBlank
    private String region;

    public ChannelType getChannel() { return channel; }
    public void setChannel(ChannelType channel) { this.channel = channel; }
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
}
