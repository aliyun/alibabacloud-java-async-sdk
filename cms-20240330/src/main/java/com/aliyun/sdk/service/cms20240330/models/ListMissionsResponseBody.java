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
 * {@link ListMissionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListMissionsResponseBody</p>
 */
public class ListMissionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("missions")
    private java.util.List<Missions> missions;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("total")
    private Integer total;

    private ListMissionsResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.missions = builder.missions;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListMissionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return missions
     */
    public java.util.List<Missions> getMissions() {
        return this.missions;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    public static final class Builder {
        private Integer maxResults; 
        private java.util.List<Missions> missions; 
        private String nextToken; 
        private String requestId; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(ListMissionsResponseBody model) {
            this.maxResults = model.maxResults;
            this.missions = model.missions;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.total = model.total;
        } 

        /**
         * <p>The maximum number of items returned per page in this query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The list of missions returned on the current page.</p>
         */
        public Builder missions(java.util.List<Missions> missions) {
            this.missions = missions;
            return this;
        }

        /**
         * <p>The pagination cursor for the next page. If more results are available, pass this value as the nextToken parameter in the next request. If no more results are available, an empty string is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>pY4F9_xA2-Vw1Q6R3s0nBA</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the request. You can use the ID to locate and troubleshoot call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>7C3E1A5B-68E0-4D6C-92BB-8C7D6A1E5D20</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of missions that meet the filter conditions and are visible to the caller, including all pages.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public ListMissionsResponseBody build() {
            return new ListMissionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListMissionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListMissionsResponseBody</p>
     */
    public static class NotificationPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("hilChannels")
        private java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels;

        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private NotificationPolicy(Builder builder) {
            this.hilChannels = builder.hilChannels;
            this.region = builder.region;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NotificationPolicy create() {
            return builder().build();
        }

        /**
         * @return hilChannels
         */
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> getHilChannels() {
            return this.hilChannels;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels; 
            private String region; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(NotificationPolicy model) {
                this.hilChannels = model.hilChannels;
                this.region = model.region;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The HIL IM notification channels.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;slack&quot;:[{&quot;id&quot;:&quot;C0123456789&quot;,&quot;displayName&quot;:&quot;Inspection notification group&quot;,&quot;targetType&quot;:&quot;group&quot;}]}</p>
             */
            public Builder hilChannels(java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels) {
                this.hilChannels = hilChannels;
                return this;
            }

            /**
             * <p>The ID of the region used by the notification policy. An empty string is returned if it is not configured.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The name of the workspace used by the notification policy. An empty string is returned if it is not configured.</p>
             * 
             * <strong>example:</strong>
             * <p>ops-demo</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public NotificationPolicy build() {
                return new NotificationPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListMissionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListMissionsResponseBody</p>
     */
    public static class Missions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("digitalEmployeeName")
        private String digitalEmployeeName;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("notificationPolicy")
        private NotificationPolicy notificationPolicy;

        @com.aliyun.core.annotation.NameInMap("updateTime")
        private String updateTime;

        @com.aliyun.core.annotation.NameInMap("variables")
        private java.util.Map<String, ?> variables;

        private Missions(Builder builder) {
            this.createTime = builder.createTime;
            this.digitalEmployeeName = builder.digitalEmployeeName;
            this.displayName = builder.displayName;
            this.enabled = builder.enabled;
            this.name = builder.name;
            this.notificationPolicy = builder.notificationPolicy;
            this.updateTime = builder.updateTime;
            this.variables = builder.variables;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Missions create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return digitalEmployeeName
         */
        public String getDigitalEmployeeName() {
            return this.digitalEmployeeName;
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
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return notificationPolicy
         */
        public NotificationPolicy getNotificationPolicy() {
            return this.notificationPolicy;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        /**
         * @return variables
         */
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

        public static final class Builder {
            private String createTime; 
            private String digitalEmployeeName; 
            private String displayName; 
            private Boolean enabled; 
            private String name; 
            private NotificationPolicy notificationPolicy; 
            private String updateTime; 
            private java.util.Map<String, ?> variables; 

            private Builder() {
            } 

            private Builder(Missions model) {
                this.createTime = model.createTime;
                this.digitalEmployeeName = model.digitalEmployeeName;
                this.displayName = model.displayName;
                this.enabled = model.enabled;
                this.name = model.name;
                this.notificationPolicy = model.notificationPolicy;
                this.updateTime = model.updateTime;
                this.variables = model.variables;
            } 

            /**
             * <p>The time when the mission was created. The time is in the ISO 8601 format.</p>
             * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-01T00:00:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The name of the digital employee associated with the mission.</p>
             * 
             * <strong>example:</strong>
             * <p>custom-emp</p>
             */
            public Builder digitalEmployeeName(String digitalEmployeeName) {
                this.digitalEmployeeName = digitalEmployeeName;
                return this;
            }

            /**
             * <p>The display name of the mission.</p>
             * 
             * <strong>example:</strong>
             * <p>Routine inspection task</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Indicates whether the mission is enabled. A value of true indicates that the mission is enabled. A value of false indicates that the mission is disabled.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The resource name of the mission.</p>
             * 
             * <strong>example:</strong>
             * <p>plain-mission</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The notification policy of the mission, which includes the region, workspace, and human-in-the-loop (HIL) instant messaging notification channels.</p>
             */
            public Builder notificationPolicy(NotificationPolicy notificationPolicy) {
                this.notificationPolicy = notificationPolicy;
                return this;
            }

            /**
             * <p>The time when the mission was last updated. The time is in the ISO 8601 format.</p>
             * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-02T00:00:00Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * <p>The runtime variables of the mission, returned as an object consisting of variable names and string values.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;workspace&quot;:&quot;ops-demo&quot;}</p>
             */
            public Builder variables(java.util.Map<String, ?> variables) {
                this.variables = variables;
                return this;
            }

            public Missions build() {
                return new Missions(this);
            } 

        } 

    }
}
