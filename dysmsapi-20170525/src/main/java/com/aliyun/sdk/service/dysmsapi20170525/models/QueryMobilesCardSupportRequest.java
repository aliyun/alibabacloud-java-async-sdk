// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link QueryMobilesCardSupportRequest} extends {@link RequestModel}
 *
 * <p>QueryMobilesCardSupportRequest</p>
 */
public class QueryMobilesCardSupportRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EncryptType")
    @com.aliyun.core.annotation.Validation(maxLength = 100)
    private String encryptType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Mobiles")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<java.util.Map<String, ?>> mobiles;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String templateCode;

    private QueryMobilesCardSupportRequest(Builder builder) {
        super(builder);
        this.encryptType = builder.encryptType;
        this.mobiles = builder.mobiles;
        this.templateCode = builder.templateCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryMobilesCardSupportRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return encryptType
     */
    public String getEncryptType() {
        return this.encryptType;
    }

    /**
     * @return mobiles
     */
    public java.util.List<java.util.Map<String, ?>> getMobiles() {
        return this.mobiles;
    }

    /**
     * @return templateCode
     */
    public String getTemplateCode() {
        return this.templateCode;
    }

    public static final class Builder extends Request.Builder<QueryMobilesCardSupportRequest, Builder> {
        private String encryptType; 
        private java.util.List<java.util.Map<String, ?>> mobiles; 
        private String templateCode; 

        private Builder() {
            super();
        } 

        private Builder(QueryMobilesCardSupportRequest request) {
            super(request);
            this.encryptType = request.encryptType;
            this.mobiles = request.mobiles;
            this.templateCode = request.templateCode;
        } 

        /**
         * <p>The encryption method for phone numbers. Valid values:</p>
         * <ul>
         * <li>SHA1: SHA1 encryption.</li>
         * <li>NORMAL: No encryption. Phone numbers are transmitted in plaintext.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        public Builder encryptType(String encryptType) {
            this.putQueryParameter("EncryptType", encryptType);
            this.encryptType = encryptType;
            return this;
        }

        /**
         * <p>The list of phone numbers.</p>
         * <p>This parameter is required.</p>
         */
        public Builder mobiles(java.util.List<java.util.Map<String, ?>> mobiles) {
            String mobilesShrink = shrink(mobiles, "Mobiles", "json");
            this.putQueryParameter("Mobiles", mobilesShrink);
            this.mobiles = mobiles;
            return this;
        }

        /**
         * <p>The code of the card SMS template. You can view the code on the China Mainland Message &gt; <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page in the console.</p>
         * <blockquote>
         * <p>The template must be a card SMS template that has been added and approved.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CARD_SMS_2****</p>
         */
        public Builder templateCode(String templateCode) {
            this.putQueryParameter("TemplateCode", templateCode);
            this.templateCode = templateCode;
            return this;
        }

        @Override
        public QueryMobilesCardSupportRequest build() {
            return new QueryMobilesCardSupportRequest(this);
        } 

    } 

}
