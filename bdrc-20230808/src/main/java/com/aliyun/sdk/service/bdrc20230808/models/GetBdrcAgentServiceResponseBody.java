// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bdrc20230808.models;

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
 * {@link GetBdrcAgentServiceResponseBody} extends {@link TeaModel}
 *
 * <p>GetBdrcAgentServiceResponseBody</p>
 */
public class GetBdrcAgentServiceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetBdrcAgentServiceResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetBdrcAgentServiceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetBdrcAgentServiceResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The activation information of the Agent service.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The unique ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>700683DE-***-7DF9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetBdrcAgentServiceResponseBody build() {
            return new GetBdrcAgentServiceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetBdrcAgentServiceResponseBody} extends {@link TeaModel}
     *
     * <p>GetBdrcAgentServiceResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OpenTime")
        private Long openTime;

        @com.aliyun.core.annotation.NameInMap("ServiceStatus")
        private String serviceStatus;

        private Data(Builder builder) {
            this.openTime = builder.openTime;
            this.serviceStatus = builder.serviceStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return openTime
         */
        public Long getOpenTime() {
            return this.openTime;
        }

        /**
         * @return serviceStatus
         */
        public String getServiceStatus() {
            return this.serviceStatus;
        }

        public static final class Builder {
            private Long openTime; 
            private String serviceStatus; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.openTime = model.openTime;
                this.serviceStatus = model.serviceStatus;
            } 

            /**
             * <p>The activation time of the service. The value is a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1764835200</p>
             */
            public Builder openTime(Long openTime) {
                this.openTime = openTime;
                return this;
            }

            /**
             * <p>The activation status of the service. Valid values:</p>
             * <ul>
             * <li>NOT_OPEN: Not activated.</li>
             * <li>OPENED: Activated.</li>
             * <li>CEASED: Suspending.</li>
             * <li>CLOSED: Closed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>OPENED</p>
             */
            public Builder serviceStatus(String serviceStatus) {
                this.serviceStatus = serviceStatus;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
