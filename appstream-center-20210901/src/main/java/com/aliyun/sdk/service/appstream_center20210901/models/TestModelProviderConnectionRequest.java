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
 * {@link TestModelProviderConnectionRequest} extends {@link RequestModel}
 *
 * <p>TestModelProviderConnectionRequest</p>
 */
public class TestModelProviderConnectionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProviderTemplateId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String providerTemplateId;

    private TestModelProviderConnectionRequest(Builder builder) {
        super(builder);
        this.providerTemplateId = builder.providerTemplateId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TestModelProviderConnectionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return providerTemplateId
     */
    public String getProviderTemplateId() {
        return this.providerTemplateId;
    }

    public static final class Builder extends Request.Builder<TestModelProviderConnectionRequest, Builder> {
        private String providerTemplateId; 

        private Builder() {
            super();
        } 

        private Builder(TestModelProviderConnectionRequest request) {
            super(request);
            this.providerTemplateId = request.providerTemplateId;
        } 

        /**
         * <p>The ID of the configuration selected by the current tenant in the provider list.</p>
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
        public TestModelProviderConnectionRequest build() {
            return new TestModelProviderConnectionRequest(this);
        } 

    } 

}
