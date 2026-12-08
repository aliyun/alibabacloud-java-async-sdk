// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link Gym} extends {@link TeaModel}
 *
 * <p>Gym</p>
 */
public class Gym extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("actions")
    private java.util.List<GymAction> actions;

    @com.aliyun.core.annotation.NameInMap("assets")
    private Assets assets;

    @com.aliyun.core.annotation.NameInMap("config")
    private java.util.Map<String, ?> config;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("desiredState")
    private String desiredState;

    @com.aliyun.core.annotation.NameInMap("displayName")
    private String displayName;

    @com.aliyun.core.annotation.NameInMap("gymId")
    private String gymId;

    @com.aliyun.core.annotation.NameInMap("healthCode")
    private String healthCode;

    @com.aliyun.core.annotation.NameInMap("lastSeenAt")
    private String lastSeenAt;

    @com.aliyun.core.annotation.NameInMap("maxConcurrency")
    private Long maxConcurrency;

    @com.aliyun.core.annotation.NameInMap("occupancy")
    private String occupancy;

    @com.aliyun.core.annotation.NameInMap("occupiedBy")
    private String occupiedBy;

    @com.aliyun.core.annotation.NameInMap("runtimeInfo")
    private java.util.Map<String, ?> runtimeInfo;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    @com.aliyun.core.annotation.NameInMap("updateTime")
    private String updateTime;

    private Gym(Builder builder) {
        this.actions = builder.actions;
        this.assets = builder.assets;
        this.config = builder.config;
        this.createTime = builder.createTime;
        this.description = builder.description;
        this.desiredState = builder.desiredState;
        this.displayName = builder.displayName;
        this.gymId = builder.gymId;
        this.healthCode = builder.healthCode;
        this.lastSeenAt = builder.lastSeenAt;
        this.maxConcurrency = builder.maxConcurrency;
        this.occupancy = builder.occupancy;
        this.occupiedBy = builder.occupiedBy;
        this.runtimeInfo = builder.runtimeInfo;
        this.status = builder.status;
        this.type = builder.type;
        this.updateTime = builder.updateTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Gym create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return actions
     */
    public java.util.List<GymAction> getActions() {
        return this.actions;
    }

    /**
     * @return assets
     */
    public Assets getAssets() {
        return this.assets;
    }

    /**
     * @return config
     */
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return desiredState
     */
    public String getDesiredState() {
        return this.desiredState;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return gymId
     */
    public String getGymId() {
        return this.gymId;
    }

    /**
     * @return healthCode
     */
    public String getHealthCode() {
        return this.healthCode;
    }

    /**
     * @return lastSeenAt
     */
    public String getLastSeenAt() {
        return this.lastSeenAt;
    }

    /**
     * @return maxConcurrency
     */
    public Long getMaxConcurrency() {
        return this.maxConcurrency;
    }

    /**
     * @return occupancy
     */
    public String getOccupancy() {
        return this.occupancy;
    }

    /**
     * @return occupiedBy
     */
    public String getOccupiedBy() {
        return this.occupiedBy;
    }

    /**
     * @return runtimeInfo
     */
    public java.util.Map<String, ?> getRuntimeInfo() {
        return this.runtimeInfo;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return updateTime
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    public static final class Builder {
        private java.util.List<GymAction> actions; 
        private Assets assets; 
        private java.util.Map<String, ?> config; 
        private String createTime; 
        private String description; 
        private String desiredState; 
        private String displayName; 
        private String gymId; 
        private String healthCode; 
        private String lastSeenAt; 
        private Long maxConcurrency; 
        private String occupancy; 
        private String occupiedBy; 
        private java.util.Map<String, ?> runtimeInfo; 
        private String status; 
        private String type; 
        private String updateTime; 

        private Builder() {
        } 

        private Builder(Gym model) {
            this.actions = model.actions;
            this.assets = model.assets;
            this.config = model.config;
            this.createTime = model.createTime;
            this.description = model.description;
            this.desiredState = model.desiredState;
            this.displayName = model.displayName;
            this.gymId = model.gymId;
            this.healthCode = model.healthCode;
            this.lastSeenAt = model.lastSeenAt;
            this.maxConcurrency = model.maxConcurrency;
            this.occupancy = model.occupancy;
            this.occupiedBy = model.occupiedBy;
            this.runtimeInfo = model.runtimeInfo;
            this.status = model.status;
            this.type = model.type;
            this.updateTime = model.updateTime;
        } 

        /**
         * <p>The list of recent gym action records in descending order of update time. This corresponds to InvokeGymAction. ListGyms omits the params and result fields of each action.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;action&quot;:&quot;smoke&quot;,&quot;status&quot;:&quot;passed&quot;,&quot;triggerId&quot;:&quot;smoke-001&quot;}]</p>
         */
        public Builder actions(java.util.List<GymAction> actions) {
            this.actions = actions;
            return this;
        }

        /**
         * <p>The gym assets. This field is returned only when includeAssets is set to true in GetGym. The prompt and skill bodies share a 1.5 MiB budget.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;prompts&quot;:[{&quot;assetId&quot;:&quot;prompt-system&quot;,&quot;name&quot;:&quot;system.md&quot;,&quot;targetId&quot;:&quot;prompts/system.md&quot;,&quot;content&quot;:&quot;请回答用户的问题。&quot;}],&quot;skills&quot;:[],&quot;truncated&quot;:false}</p>
         */
        public Builder assets(Assets assets) {
            this.assets = assets;
            return this;
        }

        /**
         * <p>The type-specific extended configuration, merged by explicit subfields.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder config(java.util.Map<String, ?> config) {
            this.config = config;
            return this;
        }

        /**
         * <p>The time when the resource was created in ISO 8601 format. The original value is retained upon the first binding.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-30T08:45:00Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The description of the gym, which can be up to 512 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Linux gym for the Q&amp;A bot</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The desired O&amp;M state. Valid values: active, draining, and disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        public Builder desiredState(String desiredState) {
            this.desiredState = desiredState;
            return this;
        }

        /**
         * <p>The display name of the gym, which must be 1 to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Q&amp;A bot gym</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The gym ID, which is an immutable canonical lowercase UUIDv4 after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440001</p>
         */
        public Builder gymId(String gymId) {
            this.gymId = gymId;
            return this;
        }

        /**
         * <p>The health diagnostic code. This value is an empty string when the gym is healthy and ready.</p>
         * 
         * <strong>example:</strong>
         * <p>missing_python</p>
         */
        public Builder healthCode(String healthCode) {
            this.healthCode = healthCode;
            return this;
        }

        /**
         * <p>The time of the last heartbeat in ISO 8601 format. This field is omitted if the gym has not been registered for the first time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-30T08:45:00Z</p>
         */
        public Builder lastSeenAt(String lastSeenAt) {
            this.lastSeenAt = lastSeenAt;
            return this;
        }

        /**
         * <p>The maximum number of parallel items per run reported by the client gym.yaml file. This parameter is read-only. The value is 0 if the gym is not registered.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder maxConcurrency(Long maxConcurrency) {
            this.maxConcurrency = maxConcurrency;
            return this;
        }

        /**
         * <p>The occupancy status. Valid values: idle, busy, and needs_restore.</p>
         * 
         * <strong>example:</strong>
         * <p>idle</p>
         */
        public Builder occupancy(String occupancy) {
            this.occupancy = occupancy;
            return this;
        }

        /**
         * <p>The identifier of the entity that currently occupies the gym, such as a run ID. This value is an empty string when the gym is idle.</p>
         * 
         * <strong>example:</strong>
         * <p>run_9c314b73e1af55a0</p>
         */
        public Builder occupiedBy(String occupiedBy) {
            this.occupiedBy = occupiedBy;
            return this;
        }

        /**
         * <p>The read-only runtime and observation information interpreted by the gym type, such as the client version, resource metrics, and in-flight execution progress reported by local_gym. Unreported fields are omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;clientVersion&quot;:&quot;0.4.0&quot;,&quot;protocolVersion&quot;:&quot;v1&quot;,&quot;keyEnrolled&quot;:true}</p>
         */
        public Builder runtimeInfo(java.util.Map<String, ?> runtimeInfo) {
            this.runtimeInfo = runtimeInfo;
            return this;
        }

        /**
         * <p>The running status. Valid values: pending, online, degraded, and offline. If the gym is online but fails self-checks, the status converges to degraded.</p>
         * 
         * <strong>example:</strong>
         * <p>online</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The type of the gym. This parameter is immutable after creation. The current valid value is local_gym.</p>
         * 
         * <strong>example:</strong>
         * <p>local_gym</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>The time when the resource was last updated in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-30T08:45:00Z</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        public Gym build() {
            return new Gym(this);
        } 

    } 

    /**
     * 
     * {@link Gym} extends {@link TeaModel}
     *
     * <p>Gym</p>
     */
    public static class Assets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("prompts")
        private java.util.List<GymAsset> prompts;

        @com.aliyun.core.annotation.NameInMap("skills")
        private java.util.List<GymAsset> skills;

        @com.aliyun.core.annotation.NameInMap("truncated")
        private Boolean truncated;

        private Assets(Builder builder) {
            this.prompts = builder.prompts;
            this.skills = builder.skills;
            this.truncated = builder.truncated;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Assets create() {
            return builder().build();
        }

        /**
         * @return prompts
         */
        public java.util.List<GymAsset> getPrompts() {
            return this.prompts;
        }

        /**
         * @return skills
         */
        public java.util.List<GymAsset> getSkills() {
            return this.skills;
        }

        /**
         * @return truncated
         */
        public Boolean getTruncated() {
            return this.truncated;
        }

        public static final class Builder {
            private java.util.List<GymAsset> prompts; 
            private java.util.List<GymAsset> skills; 
            private Boolean truncated; 

            private Builder() {
            } 

            private Builder(Assets model) {
                this.prompts = model.prompts;
                this.skills = model.skills;
                this.truncated = model.truncated;
            } 

            /**
             * <p>The prompt snapshot entries.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;assetId&quot;:&quot;prompt-system&quot;,&quot;name&quot;:&quot;system.md&quot;,&quot;targetId&quot;:&quot;prompts/system.md&quot;,&quot;content&quot;:&quot;请回答用户的问题。&quot;}]</p>
             */
            public Builder prompts(java.util.List<GymAsset> prompts) {
                this.prompts = prompts;
                return this;
            }

            /**
             * <p>The skill snapshot entries.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;name&quot;:&quot;support&quot;,&quot;targetId&quot;:&quot;skills/support/SKILL.md&quot;,&quot;version&quot;:&quot;1.0.0&quot;}]</p>
             */
            public Builder skills(java.util.List<GymAsset> skills) {
                this.skills = skills;
                return this;
            }

            /**
             * <p>Specifies whether the snapshot or returned asset content is truncated.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder truncated(Boolean truncated) {
                this.truncated = truncated;
                return this;
            }

            public Assets build() {
                return new Assets(this);
            } 

        } 

    }
}
