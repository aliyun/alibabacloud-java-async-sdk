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
 * {@link ProxyApiForMemberAccountResponseBody} extends {@link TeaModel}
 *
 * <p>ProxyApiForMemberAccountResponseBody</p>
 */
public class ProxyApiForMemberAccountResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private String data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ProxyApiForMemberAccountResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ProxyApiForMemberAccountResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public String getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ProxyApiForMemberAccountResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response content of the proxied API, returned as a JSON string. Exceptions captured during proxy execution are also serialized into this field.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;body&quot;:{&quot;requestId&quot;:&quot;B8E87A64-C589-53F2-A710-EB6D1D0C69E4&quot;,&quot;tagKeys&quot;:[&quot;test_key&quot;]},&quot;headers&quot;:{&quot;content-type&quot;:&quot;application/json&quot;},&quot;statusCode&quot;:200}</p>
         */
        public Builder data(String data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>D4E8B2C1-6F3A-52D7-9C40-81A57E2F6B94</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ProxyApiForMemberAccountResponseBody build() {
            return new ProxyApiForMemberAccountResponseBody(this);
        } 

    } 

}
