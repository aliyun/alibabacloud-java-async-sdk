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
 * {@link GetQuotaRoutingRuleResponseBody} extends {@link TeaModel}
 *
 * <p>GetQuotaRoutingRuleResponseBody</p>
 */
public class GetQuotaRoutingRuleResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetQuotaRoutingRuleResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetQuotaRoutingRuleResponseBody create() {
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

        private Builder(GetQuotaRoutingRuleResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The configuration of the specified routing rule.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The ID of the request. You can use the request ID to query request logs and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetQuotaRoutingRuleResponseBody build() {
            return new GetQuotaRoutingRuleResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetQuotaRoutingRuleResponseBody} extends {@link TeaModel}
     *
     * <p>GetQuotaRoutingRuleResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("priorityRange")
        private java.util.List<Integer> priorityRange;

        @com.aliyun.core.annotation.NameInMap("productIdList")
        private java.util.List<String> productIdList;

        @com.aliyun.core.annotation.NameInMap("projectList")
        private java.util.List<String> projectList;

        @com.aliyun.core.annotation.NameInMap("settings")
        private java.util.Map<String, String> settings;

        @com.aliyun.core.annotation.NameInMap("typeList")
        private java.util.List<String> typeList;

        @com.aliyun.core.annotation.NameInMap("userList")
        private java.util.List<String> userList;

        private Data(Builder builder) {
            this.mode = builder.mode;
            this.name = builder.name;
            this.priorityRange = builder.priorityRange;
            this.productIdList = builder.productIdList;
            this.projectList = builder.projectList;
            this.settings = builder.settings;
            this.typeList = builder.typeList;
            this.userList = builder.userList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return priorityRange
         */
        public java.util.List<Integer> getPriorityRange() {
            return this.priorityRange;
        }

        /**
         * @return productIdList
         */
        public java.util.List<String> getProductIdList() {
            return this.productIdList;
        }

        /**
         * @return projectList
         */
        public java.util.List<String> getProjectList() {
            return this.projectList;
        }

        /**
         * @return settings
         */
        public java.util.Map<String, String> getSettings() {
            return this.settings;
        }

        /**
         * @return typeList
         */
        public java.util.List<String> getTypeList() {
            return this.typeList;
        }

        /**
         * @return userList
         */
        public java.util.List<String> getUserList() {
            return this.userList;
        }

        public static final class Builder {
            private String mode; 
            private String name; 
            private java.util.List<Integer> priorityRange; 
            private java.util.List<String> productIdList; 
            private java.util.List<String> projectList; 
            private java.util.Map<String, String> settings; 
            private java.util.List<String> typeList; 
            private java.util.List<String> userList; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.mode = model.mode;
                this.name = model.name;
                this.priorityRange = model.priorityRange;
                this.productIdList = model.productIdList;
                this.projectList = model.projectList;
                this.settings = model.settings;
                this.typeList = model.typeList;
                this.userList = model.userList;
            } 

            /**
             * <p>The routing mode of the rule. The example indicates the exclusive mode.</p>
             * 
             * <strong>example:</strong>
             * <p>EXCLUSIVE</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The name of the routing rule.</p>
             * 
             * <strong>example:</strong>
             * <p>example_route_rule</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The matched job priority range.</p>
             */
            public Builder priorityRange(java.util.List<Integer> priorityRange) {
                this.priorityRange = priorityRange;
                return this;
            }

            /**
             * <p>The list of matched product IDs.</p>
             */
            public Builder productIdList(java.util.List<String> productIdList) {
                this.productIdList = productIdList;
                return this;
            }

            /**
             * <p>The list of matched project names.</p>
             */
            public Builder projectList(java.util.List<String> projectList) {
                this.projectList = projectList;
                return this;
            }

            /**
             * <p>The additional settings of the rule, returned as key-value pairs.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;odps.sql.type.system.odps2&quot;:&quot;true&quot;}</p>
             */
            public Builder settings(java.util.Map<String, String> settings) {
                this.settings = settings;
                return this;
            }

            /**
             * <p>The list of matched job types.</p>
             */
            public Builder typeList(java.util.List<String> typeList) {
                this.typeList = typeList;
                return this;
            }

            /**
             * <p>The list of matched user identifiers.</p>
             */
            public Builder userList(java.util.List<String> userList) {
                this.userList = userList;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
