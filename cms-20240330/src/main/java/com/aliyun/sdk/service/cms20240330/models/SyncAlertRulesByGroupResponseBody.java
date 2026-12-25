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
 * {@link SyncAlertRulesByGroupResponseBody} extends {@link TeaModel}
 *
 * <p>SyncAlertRulesByGroupResponseBody</p>
 */
public class SyncAlertRulesByGroupResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private SyncAlertRulesByGroupResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SyncAlertRulesByGroupResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SyncAlertRulesByGroupResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of alert rules that are created or updated in the current synchronization.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>C9A183F2-8B73-4216-A6B3-5AD21F679B40</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SyncAlertRulesByGroupResponseBody build() {
            return new SyncAlertRulesByGroupResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SyncAlertRulesByGroupResponseBody} extends {@link TeaModel}
     *
     * <p>SyncAlertRulesByGroupResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("alertRuleId")
        private String alertRuleId;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("group")
        private String group;

        @com.aliyun.core.annotation.NameInMap("level")
        private String level;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private Data(Builder builder) {
            this.alertRuleId = builder.alertRuleId;
            this.displayName = builder.displayName;
            this.enabled = builder.enabled;
            this.group = builder.group;
            this.level = builder.level;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return alertRuleId
         */
        public String getAlertRuleId() {
            return this.alertRuleId;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return group
         */
        public String getGroup() {
            return this.group;
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String alertRuleId; 
            private String displayName; 
            private Boolean enabled; 
            private String group; 
            private String level; 
            private String status; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.alertRuleId = model.alertRuleId;
                this.displayName = model.displayName;
                this.enabled = model.enabled;
                this.group = model.group;
                this.level = model.level;
                this.status = model.status;
            } 

            /**
             * <p>The unique identifier of the alert rule.</p>
             * 
             * <strong>example:</strong>
             * <p>3b78c862-a4d9-4e68-9e05-1c6d8ef29837</p>
             */
            public Builder alertRuleId(String alertRuleId) {
                this.alertRuleId = alertRuleId;
                return this;
            }

            /**
             * <p>The display name of the alert rule in the synchronization result.</p>
             * 
             * <strong>example:</strong>
             * <p>cpu-usage-high</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The enabling status of the alert rule after synchronization. A value of <code>true</code> indicates that the rule is enabled. A value of <code>false</code> indicates that the rule is disabled.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The name of the group to which the alert rule belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-cpu</p>
             */
            public Builder group(String group) {
                this.group = group;
                return this;
            }

            /**
             * <p>The severity level of the alert rule. For example, <code>WARNING</code> indicates a warning alert.</p>
             * 
             * <strong>example:</strong>
             * <p>WARNING</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            /**
             * <p>The status of the alert rule. The initial status of a newly created rule is <code>Ok</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>Ok</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
