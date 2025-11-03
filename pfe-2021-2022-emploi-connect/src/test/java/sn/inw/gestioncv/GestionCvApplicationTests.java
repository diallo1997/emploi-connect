package sn.inw.gestioncv;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockMultipartFile;
import sn.inw.gestioncv.entities.Candidature;
import sn.inw.gestioncv.services.CandidatureService;
import sn.inw.gestioncv.services.FileStorageService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class GestionCvApplicationTests {

	@Test
	void contextLoads() {
	}
	@Autowired
	private CandidatureService candidatureService;

	@MockBean
	private FileStorageService fileStorageService;



	@Test
	public void testSoumettreCandidatureAvecFichiers() throws Exception {
		MockMultipartFile cvFile = new MockMultipartFile("cv", "cv.pdf", "application/pdf", "cv content".getBytes());
		MockMultipartFile lettreFile = new MockMultipartFile("lettre", "lettre.pdf", "application/pdf", "lettre content".getBytes());

		Mockito.when(fileStorageService.saveFile(cvFile, "1_cv_cv.pdf")).thenReturn("uploads/candidatures/1_cv_cv.pdf");
		Mockito.when(fileStorageService.saveFile(lettreFile, "1_lettre_lettre.pdf")).thenReturn("uploads/candidatures/1_lettre_lettre.pdf");

		Candidature candidature = candidatureService.soumettreCandidature(2L, 4L, cvFile, lettreFile);

		assertNotNull(candidature);
		assertEquals("uploads/candidatures/1_cv_cv.pdf", candidature.getCv());
		assertEquals("uploads/candidatures/1_lettre_lettre.pdf", candidature.getLettreDeMotivation());
	}
}
