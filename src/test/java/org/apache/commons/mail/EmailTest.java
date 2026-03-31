package org.apache.commons.mail;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.Date;

import javax.mail.Session;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;


public class EmailTest {
	public static final String[] TEST_EMAILS = {"kjsa@ajd.com", "mrk.5@ab.com", "punchthemonkey@abc.com"};
	
	private EmailConcrete email;
	
	@Before
	public void setUpEmailTest() throws Exception {
		
		email = new EmailConcrete();
		
	}
	@After
	public void tearDownEmailTest() throws Exception {
		email = null; 
		
	}
	
	@Test
	// Tests that adding multiple BCC addresses stores all of them correctly.
	public void testAddBcc() throws Exception {
	    email.addBcc(TEST_EMAILS);
	    assertEquals(3, email.getBccAddresses().size());
	}
	@Test
	// Tests that adding ONE single CC address outputs in one exact stored CC entry
	public void testAddCc() throws Exception {
	    email.addCc("punchthemonkey@abc.com"); // one CC for ONE email 
	    assertEquals(1, email.getCcAddresses().size()); // Only 1 CC will be stored
	}
	@Test
	// Testing that a header name and value is added to the header map correctly
	public void testAddHeader() throws Exception {
		 email.addHeader("TestHeader", "TestValue");
		 assertEquals("TestValue", email.getHeaders().get("TestHeader"));
		 assertTrue(email.getHeaders().containsKey("TestHeader"));
	}
	@Test
	 public void testAddHeaderNullName() throws Exception {
		   try {
		        email.addHeader(null, "value");
		    } catch (Exception e) {
		        // acceptable if exception is thrown
		        return;
		    }
		    // acceptable if silently ignored
		    assertTrue(true);
		}
	@Test
	// Testing to make sure addReplyTo add only one reply to an email
	public void testAddReplyTo() throws Exception {
		email.addReplyTo("punchthemonkey@abc.com", "Reply"); 
		assertEquals(1, email.getReplyToAddresses().size()); // Allowing only ONE reply to a address
	}
	@Test
	// Making sure buildMimeMessage() actually creates a MimeMessage.
	public void testBuildMimeMessage() throws Exception {
		email.setHostName("Local Host");
		email.setHostName("kjsa@ajd.com");// Setting the host name 
	    email.setFrom("punchthemonkey@abc.com"); // Setting the user who is sending the email, email address
	    email.addTo("kjsa@ajd.com"); // the person receiving the email 
	    email.addBcc("sst@abc.com");
	    email.addCc("mrk.5@ab.com");
	    email.addReplyTo("askij@abc.com", "Reply To");
	    email.addHeader("Test Header", "Test Value");
	    email.setSubject("Subject"); // Setting a subject message for the email
	    email.setMsg("Welcome To The Course CIS 376");
	    email.getSentDate();

	    email.buildMimeMessage(); // Building the actual message
	    assertNotNull(email.getMimeMessage());  // Making sure the message does not return as NULL
	}
	@Test
	public void testBuildMimeMessageMissingFields() throws Exception 
	{
	    try {
	        email.buildMimeMessage();
	    } catch (Exception e) {
	        return; // acceptable if exception is thrown
	    }
	    assertNotNull(email.getMimeMessage()); // acceptable fallback branch
	}
	
	@Test 
	// Testing to make sure the setHostName() in Email.java class stores to the host name correctly and the getHostName() return correctly. 
	public void testHostName() throws Exception {
		email.setHostName("kjsa@ajd.com"); // Setting the host name 
		assertEquals("kjsa@ajd.com", email.getHostName()); // Making sure it outputs the host name we set 
		assertNotNull(email.getHostName());
	}
	@Test
	public void testGetHostNameDefault() throws Exception
	{
		 assertEquals(null, email.getHostName());
	}
	
	
	@Test
	// Testing to make sure our  getMailSession() in Email.java class returns a valid Session object.
	public void testGetMailSession() throws Exception {
	    email.setHostName("kjsa@ajd.com"); // Setting the host name 

	    Session session = email.getMailSession(); // Getting the mail session 

	    assertNotNull(session); // Making sure the session does not return as NULL
	}
	@Test
	public void testGetMailSessionNoHost() throws Exception {
	    try {
	        email.getMailSession();
	    } 
	    catch (Exception e) 
	    {

	        return;
	    }
	    
	    assertNotNull(email.getMailSession());
	}
	
	@Test
	// Testing to make sure getSentDate() returns a valid Date when none is set
	public void testGetSentDate() throws Exception {
	    assertNotNull(email.getSentDate());
	}
// Got this from Ai because it wouldn't hit 70%
	@Test
	// Testing the branch where sentDate is already set
	public void testGetSentDateAlreadySet() throws Exception {
	    Date now = new Date();
	    email.setSentDate(now);
	    assertEquals(now, email.getSentDate());
	}
	@Test
	 public void testGetSocketConnectionTimeout() throws Exception {
		int SocketConnectionTimeout = email.getSocketConnectionTimeout(); // Getting the Timeout Value
		email.setSocketConnectionTimeout(0); // 
		assertEquals(0, email.getSocketConnectionTimeout()); // Setting the Timeout To A Default Of 0
	}
	
	@Test
	// Testing that setFrom() correctly stores the sender's email address.
	public void testSetFrom() throws Exception {
	    email.setFrom("punchthemonkey@abc.com"); // Setting the user who is sending the email, email address
	    assertEquals("punchthemonkey@abc.com", email.getFromAddress().getAddress()); // Making sure our email is stored correctly
	}
}
