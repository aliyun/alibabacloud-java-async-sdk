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
 * {@link UpdateAtiRegistrantRequest} extends {@link RequestModel}
 *
 * <p>UpdateAtiRegistrantRequest</p>
 */
public class UpdateAtiRegistrantRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Cc")
    private String cc;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("City")
    private String city;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DocumentCode")
    private String documentCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DocumentImage")
    private String documentImage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DocumentType")
    private String documentType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Email")
    private String email;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Phone")
    private String phone;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegistrantId")
    private String registrantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("State")
    private String state;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Street")
    private String street;

    private UpdateAtiRegistrantRequest(Builder builder) {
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
        this.registrantId = builder.registrantId;
        this.state = builder.state;
        this.street = builder.street;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAtiRegistrantRequest create() {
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
     * @return registrantId
     */
    public String getRegistrantId() {
        return this.registrantId;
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

    public static final class Builder extends Request.Builder<UpdateAtiRegistrantRequest, Builder> {
        private String cc; 
        private String city; 
        private String clientToken; 
        private String documentCode; 
        private String documentImage; 
        private String documentType; 
        private String email; 
        private String name; 
        private String phone; 
        private String registrantId; 
        private String state; 
        private String street; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAtiRegistrantRequest request) {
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
            this.registrantId = request.registrantId;
            this.state = request.state;
            this.street = request.street;
        } 

        /**
         * <p>The country.</p>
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
         * <p>The city.</p>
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
         * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the token, but you must make sure that the token is unique among different requests. The token can contain only ASCII characters and cannot exceed 64 characters in length.</p>
         * <p>If you do not specify this parameter, the system automatically uses the RequestId of the API request as the client token. The RequestId of each API request may be different.</p>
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
         * <p>The identity document number of the registrant. The number cannot exceed 50 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>11011239900307663x</p>
         */
        public Builder documentCode(String documentCode) {
            this.putQueryParameter("DocumentCode", documentCode);
            this.documentCode = documentCode;
            return this;
        }

        /**
         * <p>The Base64-encoded image of the identity document of the registrant. The original file size must be 50 KB to 3 MB.</p>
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
         * <p>The type of the identity document of the registrant. For more information, see the appendix for identity document types.</p>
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
         * <p>The email address. The email address cannot exceed 300 characters in length.</p>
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
         * <p>The name of the registrant. The name cannot exceed 255 characters in length.</p>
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
         * <p>The phone number of the registrant. The phone number cannot exceed 128 characters in length. If the country is China, the area code for non-mobile phone numbers must match the city.</p>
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
         * <p>The ID of the real-name registrant.</p>
         * 
         * <strong>example:</strong>
         * <p>2072277378616354816</p>
         */
        public Builder registrantId(String registrantId) {
            this.putQueryParameter("RegistrantId", registrantId);
            this.registrantId = registrantId;
            return this;
        }

        /**
         * <p>The state.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhejiang Province</p>
         */
        public Builder state(String state) {
            this.putQueryParameter("State", state);
            this.state = state;
            return this;
        }

        /**
         * <p>The street.</p>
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
        public UpdateAtiRegistrantRequest build() {
            return new UpdateAtiRegistrantRequest(this);
        } 

    } 

}
