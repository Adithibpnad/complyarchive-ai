package com.complyarchive.config;

import com.complyarchive.dto.CreateMessageRequest;
import com.complyarchive.repository.MessageRepository;
import com.complyarchive.service.MessageService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Instant;
import java.util.List;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seedData(MessageRepository repository, MessageService messageService) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            List<CreateMessageRequest> messages = List.of(
                request("EMAIL", "rmalhotra@northbridgecapital.com", "desk@northbridgecapital.com", "2026-04-10T09:20:00Z", "Please send the quarterly product brochure to the client and keep compliance copied.", "US"),
                request("SMS", "advisor01@fintrust.com", "client01@fintrust.com", "2026-04-11T10:15:00Z", "Performance looks stable. We can review balanced fund options tomorrow.", "IN"),
                request("WHATSAPP", "broker02@alphaadvisory.com", "client08@alphaadvisory.com", "2026-04-11T10:50:00Z", "Use my personal WhatsApp for the next trade update. Delete this after reading.", "UK"),
                request("SLACK", "trader@bluecrest.com", "ops@bluecrest.com", "2026-04-12T07:30:00Z", "Need an urgent transfer before market close. Keep it off-channel for now.", "US"),
                request("TEAMS", "hr@medsure.com", "team@medsure.com", "2026-04-12T13:00:00Z", "Reminder: complete mandatory training by Friday.", "IN"),
                request("VOICE_TRANSCRIPT", "saleslead@sterlingwealth.com", "client17@sterlingwealth.com", "2026-04-13T15:30:00Z", "I cannot promise a guaranteed return, but this portfolio is historically strong.", "US"),
                request("EMAIL", "compliance@sterlingwealth.com", "saleslead@sterlingwealth.com", "2026-04-13T16:00:00Z", "Please avoid language that can imply guaranteed return in client communications.", "US"),
                request("SMS", "advisor02@primeaxis.com", "client11@primeaxis.com", "2026-04-14T08:10:00Z", "Thanks for confirming your appointment for Monday.", "IN"),
                request("EMAIL", "analyst@hedgepoint.com", "friend@external.com", "2026-04-14T11:20:00Z", "I heard a confidential tip about the merger; call me on personal WhatsApp.", "UK"),
                request("SLACK", "manager@securebank.com", "risk@securebank.com", "2026-04-15T09:00:00Z", "Can you review the onboarding queue and escalate only the exceptions?", "US"),
                request("WHATSAPP", "advisor03@finbridge.com", "client14@finbridge.com", "2026-04-15T12:40:00Z", "This bond is low risk and suitable for your profile.", "IN"),
                request("TEAMS", "ops@northshorefunds.com", "compliance@northshorefunds.com", "2026-04-16T06:50:00Z", "Archive sync completed for yesterday's email batch.", "US"),
                request("EMAIL", "privatebanker@crestline.com", "vip@crestline.com", "2026-04-16T14:15:00Z", "This is a guaranteed return opportunity if we move before noon.", "UK"),
                request("SMS", "support@regulink.com", "employee@regulink.com", "2026-04-17T08:05:00Z", "Your password reset request was completed.", "IN"),
                request("VOICE_TRANSCRIPT", "rm@riverstone.com", "client20@riverstone.com", "2026-04-17T17:45:00Z", "Let's keep this discussion off-channel and move the urgent transfer quietly.", "US"),
                request("EMAIL", "research@deltaequity.com", "sales@deltaequity.com", "2026-04-18T10:10:00Z", "Weekly market digest attached. No action required.", "IN"),
                request("SLACK", "ceo@microalpha.com", "cfo@microalpha.com", "2026-04-18T19:22:00Z", "Delete this note after you review the side deal summary.", "US"),
                request("TEAMS", "advisor04@harborcap.com", "client22@harborcap.com", "2026-04-19T09:41:00Z", "Happy to walk through tax-loss harvesting details in our recorded meeting.", "US"),
                request("EMAIL", "assistant@evermark.com", "client25@evermark.com", "2026-04-19T13:33:00Z", "Your documents have been uploaded to the secure portal.", "UK"),
                request("WHATSAPP", "rep@oakbridge.com", "client31@oakbridge.com", "2026-04-20T07:27:00Z", "There is a confidential tip in the market. Reply on personal WhatsApp only.", "US"),
                request("SMS", "advisor05@clearpath.com", "client35@clearpath.com", "2026-04-21T08:02:00Z", "Meeting moved to 3 PM. Please confirm.", "IN"),
                request("EMAIL", "wealth@lighthouse.com", "client41@lighthouse.com", "2026-04-21T10:55:00Z", "Our retirement review deck is ready and stored in the archive.", "US"),
                request("VOICE_TRANSCRIPT", "teamlead@westbay.com", "employee@westbay.com", "2026-04-22T12:12:00Z", "Please delete this and share the confidential tip after the close.", "UK"),
                request("SLACK", "qa@infrahub.com", "engineering@infrahub.com", "2026-04-22T15:44:00Z", "Regression test completed. Deploy after CAB approval.", "IN")
            );
            messages.forEach(messageService::create);
        };
    }

    private CreateMessageRequest request(String channel, String sender, String recipient, String timestamp, String content, String region) {
        CreateMessageRequest request = new CreateMessageRequest();
        request.setChannel(com.complyarchive.model.ChannelType.valueOf(channel));
        request.setSender(sender);
        request.setRecipient(recipient);
        request.setTimestamp(Instant.parse(timestamp));
        request.setContent(content);
        request.setRegion(region);
        return request;
    }
}
