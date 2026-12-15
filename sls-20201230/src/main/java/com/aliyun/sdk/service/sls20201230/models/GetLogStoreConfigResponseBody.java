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
 * {@link GetLogStoreConfigResponseBody} extends {@link TeaModel}
 *
 * <p>GetLogStoreConfigResponseBody</p>
 */
public class GetLogStoreConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("clientIpHeaders")
    private java.util.List<String> clientIpHeaders;

    private GetLogStoreConfigResponseBody(Builder builder) {
        this.clientIpHeaders = builder.clientIpHeaders;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLogStoreConfigResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientIpHeaders
     */
    public java.util.List<String> getClientIpHeaders() {
        return this.clientIpHeaders;
    }

    public static final class Builder {
        private java.util.List<String> clientIpHeaders; 

        private Builder() {
        } 

        private Builder(GetLogStoreConfigResponseBody model) {
            this.clientIpHeaders = model.clientIpHeaders;
        } 

        /**
         * <p>An array of header keys used to extract the client IP address when data is written to the Logstore. The keys are case-insensitive, but their order in the array is significant. For this feature to work, enable the <code>appendMeta</code> option on the Logstore. Log Service searches the request headers for these keys in the specified order and adds the first valid IP address it finds as a log tag.</p>
         */
        public Builder clientIpHeaders(java.util.List<String> clientIpHeaders) {
            this.clientIpHeaders = clientIpHeaders;
            return this;
        }

        public GetLogStoreConfigResponseBody build() {
            return new GetLogStoreConfigResponseBody(this);
        } 

    } 

}
