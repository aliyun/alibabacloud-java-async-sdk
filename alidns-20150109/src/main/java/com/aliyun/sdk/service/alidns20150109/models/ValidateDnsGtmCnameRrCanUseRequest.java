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
 * {@link ValidateDnsGtmCnameRrCanUseRequest} extends {@link RequestModel}
 *
 * <p>ValidateDnsGtmCnameRrCanUseRequest</p>
 */
public class ValidateDnsGtmCnameRrCanUseRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CnameMode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cnameMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CnameRr")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cnameRr;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CnameType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cnameType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CnameZone")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cnameZone;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    private ValidateDnsGtmCnameRrCanUseRequest(Builder builder) {
        super(builder);
        this.cnameMode = builder.cnameMode;
        this.cnameRr = builder.cnameRr;
        this.cnameType = builder.cnameType;
        this.cnameZone = builder.cnameZone;
        this.instanceId = builder.instanceId;
        this.lang = builder.lang;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ValidateDnsGtmCnameRrCanUseRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cnameMode
     */
    public String getCnameMode() {
        return this.cnameMode;
    }

    /**
     * @return cnameRr
     */
    public String getCnameRr() {
        return this.cnameRr;
    }

    /**
     * @return cnameType
     */
    public String getCnameType() {
        return this.cnameType;
    }

    /**
     * @return cnameZone
     */
    public String getCnameZone() {
        return this.cnameZone;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    public static final class Builder extends Request.Builder<ValidateDnsGtmCnameRrCanUseRequest, Builder> {
        private String cnameMode; 
        private String cnameRr; 
        private String cnameType; 
        private String cnameZone; 
        private String instanceId; 
        private String lang; 

        private Builder() {
            super();
        } 

        private Builder(ValidateDnsGtmCnameRrCanUseRequest request) {
            super(request);
            this.cnameMode = request.cnameMode;
            this.cnameRr = request.cnameRr;
            this.cnameType = request.cnameType;
            this.cnameZone = request.cnameZone;
            this.instanceId = request.instanceId;
            this.lang = request.lang;
        } 

        /**
         * <p>The CNAME access mode. Valid values: CUSTOM (custom), SYSTEM_ASSIGN (system-assigned).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CUSTOM</p>
         */
        public Builder cnameMode(String cnameMode) {
            this.putQueryParameter("CnameMode", cnameMode);
            this.cnameMode = cnameMode;
            return this;
        }

        /**
         * <p>The custom CNAME host record to be checked.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>www</p>
         */
        public Builder cnameRr(String cnameRr) {
            this.putQueryParameter("CnameRr", cnameRr);
            this.cnameRr = cnameRr;
            return this;
        }

        /**
         * <p>The CNAME access type. Valid values: PUBLIC (Internet-facing).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLIC</p>
         */
        public Builder cnameType(String cnameType) {
            this.putQueryParameter("CnameType", cnameType);
            this.cnameType = cnameType;
            return this;
        }

        /**
         * <p>The primary domain name used for CNAME access.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder cnameZone(String cnameZone) {
            this.putQueryParameter("CnameZone", cnameZone);
            this.cnameZone = cnameZone;
            return this;
        }

        /**
         * <p>The ID of the GTM instance whose hostname is to be checked.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gtm-cn-wwo3a3hbz**</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The language of the response. Valid values: zh for Chinese, en for English.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        @Override
        public ValidateDnsGtmCnameRrCanUseRequest build() {
            return new ValidateDnsGtmCnameRrCanUseRequest(this);
        } 

    } 

}
