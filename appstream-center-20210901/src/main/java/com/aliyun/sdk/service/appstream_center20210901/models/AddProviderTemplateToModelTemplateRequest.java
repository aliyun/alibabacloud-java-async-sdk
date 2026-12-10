// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.appstream_center20210901.models;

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
 * {@link AddProviderTemplateToModelTemplateRequest} extends {@link RequestModel}
 *
 * <p>AddProviderTemplateToModelTemplateRequest</p>
 */
public class AddProviderTemplateToModelTemplateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelTemplateId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String modelTemplateId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProviderTemplateId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String providerTemplateId;

    private AddProviderTemplateToModelTemplateRequest(Builder builder) {
        super(builder);
        this.modelTemplateId = builder.modelTemplateId;
        this.providerTemplateId = builder.providerTemplateId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddProviderTemplateToModelTemplateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return modelTemplateId
     */
    public String getModelTemplateId() {
        return this.modelTemplateId;
    }

    /**
     * @return providerTemplateId
     */
    public String getProviderTemplateId() {
        return this.providerTemplateId;
    }

    public static final class Builder extends Request.Builder<AddProviderTemplateToModelTemplateRequest, Builder> {
        private String modelTemplateId; 
        private String providerTemplateId; 

        private Builder() {
            super();
        } 

        private Builder(AddProviderTemplateToModelTemplateRequest request) {
            super(request);
            this.modelTemplateId = request.modelTemplateId;
            this.providerTemplateId = request.providerTemplateId;
        } 

        /**
         * <p>The ID of the target model group. If the configuration has already been added, repeated calls return a success response.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mt-example</p>
         */
        public Builder modelTemplateId(String modelTemplateId) {
            this.putQueryParameter("ModelTemplateId", modelTemplateId);
            this.modelTemplateId = modelTemplateId;
            return this;
        }

        /**
         * <p>The ID of the third-party provider configuration selected by the current tenant, which is obtained from ListModelProviderTemplates.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mpt-example</p>
         */
        public Builder providerTemplateId(String providerTemplateId) {
            this.putQueryParameter("ProviderTemplateId", providerTemplateId);
            this.providerTemplateId = providerTemplateId;
            return this;
        }

        @Override
        public AddProviderTemplateToModelTemplateRequest build() {
            return new AddProviderTemplateToModelTemplateRequest(this);
        } 

    } 

}
