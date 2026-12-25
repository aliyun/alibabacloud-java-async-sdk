// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ProxyApiForMemberAccountRequest} extends {@link RequestModel}
 *
 * <p>ProxyApiForMemberAccountRequest</p>
 */
public class ProxyApiForMemberAccountRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("proxyApi")
    @com.aliyun.core.annotation.Validation(required = true)
    private String proxyApi;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("memberAccountId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String memberAccountId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private String body;

    private ProxyApiForMemberAccountRequest(Builder builder) {
        super(builder);
        this.proxyApi = builder.proxyApi;
        this.memberAccountId = builder.memberAccountId;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ProxyApiForMemberAccountRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return proxyApi
     */
    public String getProxyApi() {
        return this.proxyApi;
    }

    /**
     * @return memberAccountId
     */
    public String getMemberAccountId() {
        return this.memberAccountId;
    }

    /**
     * @return body
     */
    public String getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<ProxyApiForMemberAccountRequest, Builder> {
        private String proxyApi; 
        private String memberAccountId; 
        private String body; 

        private Builder() {
            super();
        } 

        private Builder(ProxyApiForMemberAccountRequest request) {
            super(request);
            this.proxyApi = request.proxyApi;
            this.memberAccountId = request.memberAccountId;
            this.body = request.body;
        } 

        /**
         * <p>The name of the proxy API. Valid values:
         * <br/>cms20240330_CreateCloudResource
         * <br/>cms20240330_DeleteCloudResource
         * <br/>cms20240330_GetCloudResource
         * <br/>cms20240330_GetCloudResourceData
         * <br/>resourcecenter20221201_ListTagKeys
         * <br/>resourcemanager20200331_ListResourceGroups</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>resourcecenter20221201_ListTagKeys</p>
         */
        public Builder proxyApi(String proxyApi) {
            this.putPathParameter("proxyApi", proxyApi);
            this.proxyApi = proxyApi;
            return this;
        }

        /**
         * <p>The ID of the target member accounts in the resource folder to invoke for this proxy.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2222222222222222</p>
         */
        public Builder memberAccountId(String memberAccountId) {
            this.putPathParameter("memberAccountId", memberAccountId);
            this.memberAccountId = memberAccountId;
            return this;
        }

        /**
         * <p>The request parameters passed to the proxied API. The request body uses a JSON object. The fields depend on the API specified by proxyApi.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;MaxResults&quot;:10}</p>
         */
        public Builder body(String body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        @Override
        public ProxyApiForMemberAccountRequest build() {
            return new ProxyApiForMemberAccountRequest(this);
        } 

    } 

}
