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
 * {@link GetServiceDictionaryResponseBody} extends {@link TeaModel}
 *
 * <p>GetServiceDictionaryResponseBody</p>
 */
public class GetServiceDictionaryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.Map<String, ?> data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetServiceDictionaryResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetServiceDictionaryResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.Map<String, ?> getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.Map<String, ?> data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetServiceDictionaryResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The dictionary query result. The outer key is the application ID (PID), the inner key is the dictionary code, and the inner value is the text corresponding to the code.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;app1&quot;:{&quot;exc1&quot;:&quot;NullPointerException&quot;}}</p>
         */
        public Builder data(java.util.Map<String, ?> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The ID of the request. You can use the request ID to locate and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>7c23e9a4-cd4b-4d9d-8fef-83d628fdc5a1</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetServiceDictionaryResponseBody build() {
            return new GetServiceDictionaryResponseBody(this);
        } 

    } 

}
