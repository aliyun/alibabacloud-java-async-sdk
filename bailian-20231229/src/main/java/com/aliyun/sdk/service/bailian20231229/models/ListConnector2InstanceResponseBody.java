// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bailian20231229.models;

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
 * {@link ListConnector2InstanceResponseBody} extends {@link TeaModel}
 *
 * <p>ListConnector2InstanceResponseBody</p>
 */
public class ListConnector2InstanceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private ListConnector2InstanceResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListConnector2InstanceResponseBody create() {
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

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private String status; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListConnector2InstanceResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.status = model.status;
            this.success = model.success;
        } 

        /**
         * <p>The response status code.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned data.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;instanceList&quot;: [
         *     {
         *       &quot;instanceId&quot;: &quot;inst_7127ac2ea3b3xxxxxxxxadfdd9_13673xxx&quot;,
         *       &quot;instanceName&quot;: &quot;test-instance-1772219375&quot;,
         *       &quot;description&quot;: &quot;123&quot;,
         *       &quot;toolkitName&quot;: &quot;yuque&quot;,
         *       &quot;toolkitCode&quot;: &quot;YUQUE&quot;,
         *       &quot;toolkitDescription&quot;: &quot;123&quot;
         *     }
         *   ],
         *   &quot;hasNext&quot;: true,
         *   &quot;maxResults&quot;: 20,
         *   &quot;nextToken&quot;: &quot;4a05405025964b51bf6686230332dc30&quot;
         * }</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The message about the request result.</p>
         * 
         * <strong>example:</strong>
         * <p>Requests throttling triggered.</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>38F6F720-17DE-58B2-8AA0-B318A3ED8A85</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The status code returned by the API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListConnector2InstanceResponseBody build() {
            return new ListConnector2InstanceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListConnector2InstanceResponseBody} extends {@link TeaModel}
     *
     * <p>ListConnector2InstanceResponseBody</p>
     */
    public static class InstanceList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("instanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("instanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("toolkitCode")
        private String toolkitCode;

        @com.aliyun.core.annotation.NameInMap("toolkitDescription")
        private String toolkitDescription;

        @com.aliyun.core.annotation.NameInMap("toolkitName")
        private String toolkitName;

        private InstanceList(Builder builder) {
            this.description = builder.description;
            this.instanceId = builder.instanceId;
            this.instanceName = builder.instanceName;
            this.toolkitCode = builder.toolkitCode;
            this.toolkitDescription = builder.toolkitDescription;
            this.toolkitName = builder.toolkitName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InstanceList create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return instanceName
         */
        public String getInstanceName() {
            return this.instanceName;
        }

        /**
         * @return toolkitCode
         */
        public String getToolkitCode() {
            return this.toolkitCode;
        }

        /**
         * @return toolkitDescription
         */
        public String getToolkitDescription() {
            return this.toolkitDescription;
        }

        /**
         * @return toolkitName
         */
        public String getToolkitName() {
            return this.toolkitName;
        }

        public static final class Builder {
            private String description; 
            private String instanceId; 
            private String instanceName; 
            private String toolkitCode; 
            private String toolkitDescription; 
            private String toolkitName; 

            private Builder() {
            } 

            private Builder(InstanceList model) {
                this.description = model.description;
                this.instanceId = model.instanceId;
                this.instanceName = model.instanceName;
                this.toolkitCode = model.toolkitCode;
                this.toolkitDescription = model.toolkitDescription;
                this.toolkitName = model.toolkitName;
            } 

            /**
             * <p>The description of the connector connection instance.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>inst_7127ac2ea3b3xxxxxxxxadfdd9_13673xxx</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The name of the connection instance.</p>
             * 
             * <strong>example:</strong>
             * <p>test-instance-1772219375</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>app code</p>
             * 
             * <strong>example:</strong>
             * <p>YUQUE</p>
             */
            public Builder toolkitCode(String toolkitCode) {
                this.toolkitCode = toolkitCode;
                return this;
            }

            /**
             * <p>The description of the application.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder toolkitDescription(String toolkitDescription) {
                this.toolkitDescription = toolkitDescription;
                return this;
            }

            /**
             * <p>The name of the application.</p>
             * 
             * <strong>example:</strong>
             * <p>yuque</p>
             */
            public Builder toolkitName(String toolkitName) {
                this.toolkitName = toolkitName;
                return this;
            }

            public InstanceList build() {
                return new InstanceList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListConnector2InstanceResponseBody} extends {@link TeaModel}
     *
     * <p>ListConnector2InstanceResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("hasNext")
        private Boolean hasNext;

        @com.aliyun.core.annotation.NameInMap("instanceList")
        private java.util.List<InstanceList> instanceList;

        @com.aliyun.core.annotation.NameInMap("maxResults")
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("nextToken")
        private String nextToken;

        private Data(Builder builder) {
            this.hasNext = builder.hasNext;
            this.instanceList = builder.instanceList;
            this.maxResults = builder.maxResults;
            this.nextToken = builder.nextToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return hasNext
         */
        public Boolean getHasNext() {
            return this.hasNext;
        }

        /**
         * @return instanceList
         */
        public java.util.List<InstanceList> getInstanceList() {
            return this.instanceList;
        }

        /**
         * @return maxResults
         */
        public Integer getMaxResults() {
            return this.maxResults;
        }

        /**
         * @return nextToken
         */
        public String getNextToken() {
            return this.nextToken;
        }

        public static final class Builder {
            private Boolean hasNext; 
            private java.util.List<InstanceList> instanceList; 
            private Integer maxResults; 
            private String nextToken; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.hasNext = model.hasNext;
                this.instanceList = model.instanceList;
                this.maxResults = model.maxResults;
                this.nextToken = model.nextToken;
            } 

            /**
             * <p>Indicates whether a next page is available.</p>
             * 
             * <strong>example:</strong>
             * <p>True</p>
             */
            public Builder hasNext(Boolean hasNext) {
                this.hasNext = hasNext;
                return this;
            }

            /**
             * <p>The list of instances.</p>
             */
            public Builder instanceList(java.util.List<InstanceList> instanceList) {
                this.instanceList = instanceList;
                return this;
            }

            /**
             * <p>The maximum number of entries to return.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>The token used for token-based pagination. Pass this token in a subsequent request to retrieve the next page.</p>
             * 
             * <strong>example:</strong>
             * <p>4a05405025964b51bf6686230332dc30</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
