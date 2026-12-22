// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link CreateAtiRegistrantRequest} extends {@link RequestModel}
 *
 * <p>CreateAtiRegistrantRequest</p>
 */
public class CreateAtiRegistrantRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Cc")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cc;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("City")
    @com.aliyun.core.annotation.Validation(required = true)
    private String city;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DocumentCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String documentCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DocumentImage")
    @com.aliyun.core.annotation.Validation(required = true)
    private String documentImage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DocumentType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String documentType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Email")
    @com.aliyun.core.annotation.Validation(required = true)
    private String email;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Phone")
    @com.aliyun.core.annotation.Validation(required = true)
    private String phone;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("State")
    @com.aliyun.core.annotation.Validation(required = true)
    private String state;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Street")
    private String street;

    private CreateAtiRegistrantRequest(Builder builder) {
        super(builder);
        this.cc = builder.cc;
        this.city = builder.city;
        this.clientToken = builder.clientToken;
        this.documentCode = builder.documentCode;
        this.documentImage = builder.documentImage;
        this.documentType = builder.documentType;
        this.email = builder.email;
        this.name = builder.name;
        this.phone = builder.phone;
        this.state = builder.state;
        this.street = builder.street;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAtiRegistrantRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cc
     */
    public String getCc() {
        return this.cc;
    }

    /**
     * @return city
     */
    public String getCity() {
        return this.city;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return documentCode
     */
    public String getDocumentCode() {
        return this.documentCode;
    }

    /**
     * @return documentImage
     */
    public String getDocumentImage() {
        return this.documentImage;
    }

    /**
     * @return documentType
     */
    public String getDocumentType() {
        return this.documentType;
    }

    /**
     * @return email
     */
    public String getEmail() {
        return this.email;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return phone
     */
    public String getPhone() {
        return this.phone;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    /**
     * @return street
     */
    public String getStreet() {
        return this.street;
    }

    public static final class Builder extends Request.Builder<CreateAtiRegistrantRequest, Builder> {
        private String cc; 
        private String city; 
        private String clientToken; 
        private String documentCode; 
        private String documentImage; 
        private String documentType; 
        private String email; 
        private String name; 
        private String phone; 
        private String state; 
        private String street; 

        private Builder() {
            super();
        } 

        private Builder(CreateAtiRegistrantRequest request) {
            super(request);
            this.cc = request.cc;
            this.city = request.city;
            this.clientToken = request.clientToken;
            this.documentCode = request.documentCode;
            this.documentImage = request.documentImage;
            this.documentType = request.documentType;
            this.email = request.email;
            this.name = request.name;
            this.phone = request.phone;
            this.state = request.state;
            this.street = request.street;
        } 

        /**
         * <p>The country or region to which the registrant belongs. Specify a two-letter country or region code based on GB/T 2659.1-2022.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>China</p>
         */
        public Builder cc(String cc) {
            this.putQueryParameter("Cc", cc);
            this.cc = cc;
            return this;
        }

        /**
         * <p>The city where the registrant is located. The city name can be up to 255 characters in length. If the country is China, the city name must comply with GB/T 2260-2007.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou</p>
         */
        public Builder city(String city) {
            this.putQueryParameter("City", city);
            this.city = city;
            return this;
        }

        /**
         * <p>Ensures the idempotence of the request. Generate a unique value from your client to ensure that the value is unique across different requests. ClientToken supports only ASCII characters and can be up to 64 characters in length.</p>
         * <blockquote>
         * <p>If you do not specify this parameter, the system automatically uses the RequestId of the API request as the ClientToken. The RequestId of each API request may vary.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>eyJhbGciOiJIUzI1NiIsInR5cC.....</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The identity document number of the registrant. The number can be up to 50 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>110123456789122341</p>
         */
        public Builder documentCode(String documentCode) {
            this.putQueryParameter("DocumentCode", documentCode);
            this.documentCode = documentCode;
            return this;
        }

        /**
         * <p>The Base64-encoded image of the identity document of the registrant. The original file size must be 50 KB to 3 MB.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Identity document image</p>
         */
        public Builder documentImage(String documentImage) {
            this.putQueryParameter("DocumentImage", documentImage);
            this.documentImage = documentImage;
            return this;
        }

        /**
         * <p>The type of the identity document of the registrant.</p>
         * <table>
         * <thead>
         * <tr>
         * <th>Field</th>
         * <th>Description</th>
         * </tr>
         * </thead>
         * <tbody><tr>
         * <td>SFZ</td>
         * <td>Resident Identity Card</td>
         * </tr>
         * <tr>
         * <td>HZ</td>
         * <td>Passport</td>
         * </tr>
         * <tr>
         * <td>ORG</td>
         * <td>Organization Code Certificate</td>
         * </tr>
         * <tr>
         * <td>YYZZ</td>
         * <td>Business License</td>
         * </tr>
         * <tr>
         * <td>BDDM</td>
         * <td>Military Unit Code</td>
         * </tr>
         * <tr>
         * <td>CHNSHXYD</td>
         * <td>Unified Social Credit Code Certificate of the People&quot;s Republic of China</td>
         * </tr>
         * <tr>
         * <td>GAJMTX</td>
         * <td>Mainland Travel Permit for Hong Kong and Macao Residents</td>
         * </tr>
         * <tr>
         * <td>GAJZZ</td>
         * <td>Residence Permit for Hong Kong and Macao Residents</td>
         * </tr>
         * <tr>
         * <td>GATLYCZD</td>
         * <td>Approval and Registration Certificate for Resident Representative Offices of Tourism Departments in Hong Kong, Macao, and Taiwan Regions</td>
         * </tr>
         * <tr>
         * <td>GAXWZNDJ</td>
         * <td>Registration Certificate for Resident Journalist Offices of Hong Kong and Macao News Agencies in the Mainland</td>
         * </tr>
         * <tr>
         * <td>GZJGZY</td>
         * <td>Notary Public Practice Certificate</td>
         * </tr>
         * <tr>
         * <td>JDDWFW</td>
         * <td>License for Paid External Services of Military Units</td>
         * </tr>
         * <tr>
         * <td>JGZ</td>
         * <td>Military Officer Certificate</td>
         * </tr>
         * <tr>
         * <td>JJHFR</td>
         * <td>Registration Certificate for Foundation Legal Persons</td>
         * </tr>
         * <tr>
         * <td>LSZY</td>
         * <td>Law Firm Practice License</td>
         * </tr>
         * <tr>
         * <td>MBFQY</td>
         * <td>Registration Certificate for Private Non-Enterprise Units</td>
         * </tr>
         * <tr>
         * <td>MBXXBX</td>
         * <td>School Running License for Private Schools</td>
         * </tr>
         * <tr>
         * <td>NCJTJJZZ</td>
         * <td>Registration Certificate for Rural Collective Economic Organizations</td>
         * </tr>
         * <tr>
         * <td>QTTYDM</td>
         * <td>Other - Unified Social Credit Code</td>
         * </tr>
         * <tr>
         * <td>SFJD</td>
         * <td>Judicial Appraisal License</td>
         * </tr>
         * <tr>
         * <td>SHTTFR</td>
         * <td>Registration Certificate for Social Group Legal Persons</td>
         * </tr>
         * <tr>
         * <td>SHFWJG</td>
         * <td>Registration Certificate for Social Service Agencies</td>
         * </tr>
         * <tr>
         * <td>SYDWFR</td>
         * <td>Legal Person Certificate for Public Institutions</td>
         * </tr>
         * <tr>
         * <td>TYDM</td>
         * <td>Unified Social Credit Code Certificate</td>
         * </tr>
         * <tr>
         * <td>YLJGZY</td>
         * <td>Medical Institution Practice License</td>
         * </tr>
         * <tr>
         * <td>ZCWYHDJZ</td>
         * <td>Registration Certificate for Arbitration Commissions</td>
         * </tr>
         * <tr>
         * <td>ZJCS</td>
         * <td>Registration Certificate for Religious Activity Venues</td>
         * </tr>
         * <tr>
         * <td>BJWSXX</td>
         * <td>School Running License for Children&quot;s Schools of Foreign Diplomatic Missions in Beijing</td>
         * </tr>
         * <tr>
         * <td>JWJG</td>
         * <td>Certificate of Overseas Institution</td>
         * </tr>
         * <tr>
         * <td>JWFZFDBJ</td>
         * <td>Registration Certificate for Representative Offices of Overseas Non-Governmental Organizations</td>
         * </tr>
         * <tr>
         * <td>WGCZJG</td>
         * <td>Registration Certificate for Resident Representative Offices of Foreign Enterprises</td>
         * </tr>
         * <tr>
         * <td>WGZHWH</td>
         * <td>Registration Certificate for Foreign Cultural Centers in China</td>
         * </tr>
         * <tr>
         * <td>WGZHXWJG</td>
         * <td>Certificate for Foreign News Agencies in China</td>
         * </tr>
         * <tr>
         * <td>WJLSFZ</td>
         * <td>Foreign Permanent Resident ID Card</td>
         * </tr>
         * <tr>
         * <td>WLCZJG</td>
         * <td>Approval and Registration Certificate for Resident Representative Offices of Foreign Government Tourism Departments</td>
         * </tr>
         * <tr>
         * <td>QT</td>
         * <td>Other</td>
         * </tr>
         * </tbody></table>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SFZ</p>
         */
        public Builder documentType(String documentType) {
            this.putQueryParameter("DocumentType", documentType);
            this.documentType = documentType;
            return this;
        }

        /**
         * <p>The email address. The email address can be up to 300 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:example@example.com">example@example.com</a></p>
         */
        public Builder email(String email) {
            this.putQueryParameter("Email", email);
            this.email = email;
            return this;
        }

        /**
         * <p>The name of the registrant. The name can be up to 255 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>John Doe</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The contact phone number of the registrant. The phone number can be up to 128 characters in length. If the country is China, the area code for non-mobile phone numbers must match the city.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>13112345678</p>
         */
        public Builder phone(String phone) {
            this.putQueryParameter("Phone", phone);
            this.phone = phone;
            return this;
        }

        /**
         * <p>The province where the registrant is located. The province name can be up to 255 characters in length. If the country is China, the province name must comply with GB/T 2260-2007.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhejiang</p>
         */
        public Builder state(String state) {
            this.putQueryParameter("State", state);
            this.state = state;
            return this;
        }

        /**
         * <p>The street address of the registrant. The address can be up to 255 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>XX District, XX Street</p>
         */
        public Builder street(String street) {
            this.putQueryParameter("Street", street);
            this.street = street;
            return this;
        }

        @Override
        public CreateAtiRegistrantRequest build() {
            return new CreateAtiRegistrantRequest(this);
        } 

    } 

}
