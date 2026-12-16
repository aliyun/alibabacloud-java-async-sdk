// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link DetectHttpApiConflictsResponseBody} extends {@link TeaModel}
 *
 * <p>DetectHttpApiConflictsResponseBody</p>
 */
public class DetectHttpApiConflictsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private DetectHttpApiConflictsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DetectHttpApiConflictsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DetectHttpApiConflictsResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The request status code. Ok indicates a successful call. To check whether conflicts are detected, view data.items.</p>
         * 
         * <strong>example:</strong>
         * <p>Ok</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The conflict detection result. You can use items to find existing resources that conflict with the detection target by domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;items&quot;:[{&quot;domainInfo&quot;:{&quot;domainId&quot;:&quot;d-cr62ts5lhtglnum***&quot;,&quot;name&quot;:&quot;api.example.com&quot;},&quot;conflicts&quot;:[{&quot;resourceType&quot;:&quot;HttpApiRoute&quot;,&quot;resourceId&quot;:&quot;api-crdclqllhtggm***&quot;,&quot;resourceName&quot;:&quot;order-service&quot;,&quot;routeInfo&quot;:{&quot;routeId&quot;:&quot;hr-cr82undlhtgrp6a***&quot;,&quot;name&quot;:&quot;list-orders&quot;},&quot;details&quot;:[{&quot;level&quot;:&quot;Critical&quot;,&quot;conflictingMatch&quot;:{&quot;match&quot;:{&quot;path&quot;:{&quot;type&quot;:&quot;Exact&quot;,&quot;value&quot;:&quot;/orders&quot;},&quot;methods&quot;:[&quot;GET&quot;],&quot;ignoreUriCase&quot;:false}},&quot;detectedMatch&quot;:{&quot;match&quot;:{&quot;path&quot;:{&quot;type&quot;:&quot;Exact&quot;,&quot;value&quot;:&quot;/orders&quot;},&quot;methods&quot;:[&quot;GET&quot;],&quot;ignoreUriCase&quot;:false}}}]}]}]}</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request-level error message, which can be used to locate the cause when a call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>parameter routeId or restApiConfig should not be empty.</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used to troubleshoot call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>393E2630-DBE7-5221-AB35-9E740675491A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DetectHttpApiConflictsResponseBody build() {
            return new DetectHttpApiConflictsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DetectHttpApiConflictsResponseBody} extends {@link TeaModel}
     *
     * <p>DetectHttpApiConflictsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("items")
        private java.util.List<ApiRouteConflictInfo> items;

        private Data(Builder builder) {
            this.items = builder.items;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return items
         */
        public java.util.List<ApiRouteConflictInfo> getItems() {
            return this.items;
        }

        public static final class Builder {
            private java.util.List<ApiRouteConflictInfo> items; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.items = model.items;
            } 

            /**
             * <p>The list of conflicts grouped by domain name. Each group lists the resources and rules that conflict under the domain name.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;domainInfo&quot;:{&quot;domainId&quot;:&quot;d-cr62ts5lhtglnum***&quot;,&quot;name&quot;:&quot;api.example.com&quot;},&quot;conflicts&quot;:[{&quot;resourceType&quot;:&quot;HttpApiRoute&quot;,&quot;resourceId&quot;:&quot;api-crdclqllhtggm***&quot;,&quot;resourceName&quot;:&quot;order-service&quot;,&quot;routeInfo&quot;:{&quot;routeId&quot;:&quot;hr-cr82undlhtgrp6a***&quot;,&quot;name&quot;:&quot;list-orders&quot;},&quot;details&quot;:[{&quot;level&quot;:&quot;Critical&quot;,&quot;conflictingMatch&quot;:{&quot;match&quot;:{&quot;path&quot;:{&quot;type&quot;:&quot;Exact&quot;,&quot;value&quot;:&quot;/orders&quot;},&quot;methods&quot;:[&quot;GET&quot;],&quot;ignoreUriCase&quot;:false}},&quot;detectedMatch&quot;:{&quot;match&quot;:{&quot;path&quot;:{&quot;type&quot;:&quot;Exact&quot;,&quot;value&quot;:&quot;/orders&quot;},&quot;methods&quot;:[&quot;GET&quot;],&quot;ignoreUriCase&quot;:false}}}]}]}]</p>
             */
            public Builder items(java.util.List<ApiRouteConflictInfo> items) {
                this.items = items;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
