package org.apache.commons.mail;

import java.util.List;
import java.util.Map;

import javax.mail.internet.InternetAddress;

public class EmailConcrete extends Email {

	@Override
public Email setMsg(String msg){
	// ToDO Auto-generated method stub
	return this;
}
/** 
 * @return headers
 */
	public Map<String, String> getHeaders() {
	    return this.headers;
	}

}
