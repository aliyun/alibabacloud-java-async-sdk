// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link GetAgentInstanceConfigRequest} extends {@link RequestModel}
 *
 * <p>GetAgentInstanceConfigRequest</p>
 */
public class GetAgentInstanceConfigRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("configType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String configType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("attributes")
    private java.util.Map<String, String> attributes;

    private GetAgentInstanceConfigRequest(Builder builder) {
        super(builder);
        this.configType = builder.configType;
        this.attributes = builder.attributes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAgentInstanceConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return configType
     */
    public String getConfigType() {
        return this.configType;
    }

    /**
     * @return attributes
     */
    public java.util.Map<String, String> getAttributes() {
        return this.attributes;
    }

    public static final class Builder extends Request.Builder<GetAgentInstanceConfigRequest, Builder> {
        private String configType; 
        private java.util.Map<String, String> attributes; 

        private Builder() {
            super();
        } 

        private Builder(GetAgentInstanceConfigRequest request) {
            super(request);
            this.configType = request.configType;
            this.attributes = request.attributes;
        } 

        /**
         * <p>The process-level configuration type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>apm_biz_trace</p>
         */
        public Builder configType(String configType) {
            this.putPathParameter("configType", configType);
            this.configType = configType;
            return this;
        }

        /**
         * <p>The process-level configuration ownership.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;workspace&quot;: &quot;test-workspace&quot;,
         *     &quot;service&quot;: &quot;test-service&quot;
         * }</p>
         */
        public Builder attributes(java.util.Map<String, String> attributes) {
            String attributesShrink = shrink(attributes, "attributes", "json");
            this.putQueryParameter("attributes", attributesShrink);
            this.attributes = attributes;
            return this;
        }

        @Override
        public GetAgentInstanceConfigRequest build() {
            return new GetAgentInstanceConfigRequest(this);
        } 

    } 

}
