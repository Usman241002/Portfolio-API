package dev.ukhalid.portfolio_api.service;

import dev.ukhalid.portfolio_api.model.Profile;
import dev.ukhalid.portfolio_api.model.enums.ProfileStatus;
import dev.ukhalid.portfolio_api.repository.ProfileRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProfileServiceTest {
    @Mock
    private ProfileRepository profileRepository;

    private ProfileService profileService;

    @BeforeEach
    void setup() {
        this.profileService = new ProfileService(profileRepository);
    }

    @Test
    void getProfile_ShouldReturnProfile () {
        Profile profile = new Profile();

        profile.setId(1);
        profile.setName("Usman Khalid");
        profile.setRole("Software Engineer");
        profile.setLocation("Birmingham, United Kingdom");
        profile.setStatus(ProfileStatus.OPEN_TO_WORK);
        profile.setEmail("usman@example.com");
        profile.setProfileUrl("https://ukhalid.dev");
        profile.setGithubUrl("https://github.com/ukhalid");
        profile.setLinkedinUrl("https://linkedin.com/in/ukhalid");
        profile.setCvUrl("/uploads/cv.pdf");

        when(profileRepository.findById(1)).thenReturn(Optional.of(profile));

        Profile retrievedProfile = this.profileService.getProfile();

        assertEquals(profile, retrievedProfile);
        verify(profileRepository).findById(1);
    }

    @Test
    void getProfile_ShouldReturnNullIfProfileDoesNotExist() {
        when(this.profileRepository.findById(1)).thenReturn(Optional.empty());

        Profile retrievedProfile = this.profileService.getProfile();

        assertNull(retrievedProfile);
        verify(profileRepository).findById(1);
    }

    @Test
    void updateProfile_ShouldReturnProfileOnUpdate() {
        Profile existingProfile = new Profile();

        existingProfile.setId(1);
        existingProfile.setName("Old Name");
        existingProfile.setRole("Software Engineer");
        existingProfile.setLocation("Birmingham, United Kingdom");
        existingProfile.setStatus(ProfileStatus.OPEN_TO_WORK);
        existingProfile.setEmail("usman@example.com");
        existingProfile.setProfileUrl("https://ukhalid.dev");
        existingProfile.setGithubUrl("https://github.com/ukhalid");
        existingProfile.setLinkedinUrl("https://linkedin.com/in/ukhalid");
        existingProfile.setCvUrl("/uploads/cv.pdf");

        Profile updatedProfile = new Profile();

        updatedProfile.setName("Usman Khalid");
        updatedProfile.setRole("Software Engineer");
        updatedProfile.setLocation("Birmingham, United Kingdom");
        updatedProfile.setStatus(ProfileStatus.OPEN_TO_WORK);
        updatedProfile.setEmail("usman@example.com");
        updatedProfile.setProfileUrl("https://ukhalid.dev");
        updatedProfile.setGithubUrl("https://github.com/ukhalid");
        updatedProfile.setLinkedinUrl("https://linkedin.com/in/ukhalid");
        updatedProfile.setCvUrl("/uploads/cv.pdf");

        when(profileRepository.findById(1)).thenReturn(Optional.of(existingProfile));

        when(profileRepository.save(existingProfile)).thenReturn(existingProfile);

        Profile result = this.profileService.updateProfile(updatedProfile);

        assertEquals(existingProfile, result);
        assertEquals(existingProfile.getName(), result.getName());
    }

    @Test
    void updateProfile_ShouldReturnNullIfProfileDoesNotExist() {
        Profile updatedProfile = new Profile();

        updatedProfile.setName("Usman Khalid");
        updatedProfile.setRole("Software Engineer");
        updatedProfile.setLocation("Birmingham, United Kingdom");
        updatedProfile.setStatus(ProfileStatus.OPEN_TO_WORK);
        updatedProfile.setEmail("usman@example.com");
        updatedProfile.setProfileUrl("https://ukhalid.dev");
        updatedProfile.setGithubUrl("https://github.com/ukhalid");
        updatedProfile.setLinkedinUrl("https://linkedin.com/in/ukhalid");
        updatedProfile.setCvUrl("/uploads/cv.pdf");

        when(profileRepository.findById(1)).thenReturn(Optional.empty());

        Profile result = this.profileService.updateProfile(updatedProfile);

        assertNull(result);
    }
}
