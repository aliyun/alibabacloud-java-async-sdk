// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link CreateNetworkLinkRequest} extends {@link RequestModel}
 *
 * <p>CreateNetworkLinkRequest</p>
 */
public class CreateNetworkLinkRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private String body;

    private CreateNetworkLinkRequest(Builder builder) {
        super(builder);
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateNetworkLinkRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return body
     */
    public String getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<CreateNetworkLinkRequest, Builder> {
        private String body; 

        private Builder() {
            super();
        } 

        private Builder(CreateNetworkLinkRequest request) {
            super(request);
            this.body = request.body;
        } 

        /**
         * <p>The JSON request body. The name parameter specifies the connection name, type specifies the connection type, region specifies the region ID, and vpcId specifies the VPC ID. For the PASSTHROUGH type, provide passthroughProperties (vSwitchId and securityGroup). For the REVERSEACCESS type, provide reverseaccessProperties (target and zoneId).</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;name&quot;:&quot;example_link&quot;,&quot;type&quot;:&quot;PASSTHROUGH&quot;,&quot;region&quot;:&quot;cn-hangzhou&quot;,&quot;vpcId&quot;:&quot;vpc-example&quot;,&quot;passthroughProperties&quot;:{&quot;vSwitchId&quot;:&quot;vsw-example&quot;,&quot;securityGroup&quot;:&quot;sg-example&quot;}}</p>
         */
        public Builder body(String body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        @Override
        public CreateNetworkLinkRequest build() {
            return new CreateNetworkLinkRequest(this);
        } 

    } 

}
