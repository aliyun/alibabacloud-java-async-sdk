// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link CheckCustomDomainCnameBindRequest} extends {@link RequestModel}
 *
 * <p>CheckCustomDomainCnameBindRequest</p>
 */
public class CheckCustomDomainCnameBindRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CustomDomain")
    private String customDomain;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MainBizType")
    private String mainBizType;

    private CheckCustomDomainCnameBindRequest(Builder builder) {
        super(builder);
        this.customDomain = builder.customDomain;
        this.mainBizType = builder.mainBizType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CheckCustomDomainCnameBindRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return customDomain
     */
    public String getCustomDomain() {
        return this.customDomain;
    }

    /**
     * @return mainBizType
     */
    public String getMainBizType() {
        return this.mainBizType;
    }

    public static final class Builder extends Request.Builder<CheckCustomDomainCnameBindRequest, Builder> {
        private String customDomain; 
        private String mainBizType; 

        private Builder() {
            super();
        } 

        private Builder(CheckCustomDomainCnameBindRequest request) {
            super(request);
            this.customDomain = request.customDomain;
            this.mainBizType = request.mainBizType;
        } 

        /**
         * <p>The domain name whose binding status is to be checked.</p>
         * 
         * <strong>example:</strong>
         * <p>desktop.example.com</p>
         */
        public Builder customDomain(String customDomain) {
            this.putBodyParameter("CustomDomain", customDomain);
            this.customDomain = customDomain;
            return this;
        }

        /**
         * <p>The primary business type.</p>
         * 
         * <strong>example:</strong>
         * <p>enterprise</p>
         */
        public Builder mainBizType(String mainBizType) {
            this.putBodyParameter("MainBizType", mainBizType);
            this.mainBizType = mainBizType;
            return this;
        }

        @Override
        public CheckCustomDomainCnameBindRequest build() {
            return new CheckCustomDomainCnameBindRequest(this);
        } 

    } 

}
