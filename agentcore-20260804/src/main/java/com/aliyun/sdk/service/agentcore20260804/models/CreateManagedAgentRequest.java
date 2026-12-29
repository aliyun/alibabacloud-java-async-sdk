// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link CreateManagedAgentRequest} extends {@link RequestModel}
 *
 * <p>CreateManagedAgentRequest</p>
 */
public class CreateManagedAgentRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private CreateManagedAgentRequestBody body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private CreateManagedAgentRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.body = builder.body;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateManagedAgentRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return body
     */
    public CreateManagedAgentRequestBody getBody() {
        return this.body;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<CreateManagedAgentRequest, Builder> {
        private String workspaceId; 
        private CreateManagedAgentRequestBody body; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateManagedAgentRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.body = request.body;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-1</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The request body.</p>
         */
        public Builder body(CreateManagedAgentRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        /**
         * <p>A reserved query parameter. The backend currently does not provide idempotency guarantees for deduplication or recovery of original acceptance results based on this identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>client-token-1</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public CreateManagedAgentRequest build() {
            return new CreateManagedAgentRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class AgenticFsMounts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accessPointId")
        private String accessPointId;

        @com.aliyun.core.annotation.NameInMap("fileSystemId")
        private String fileSystemId;

        @com.aliyun.core.annotation.NameInMap("mountPath")
        private String mountPath;

        @com.aliyun.core.annotation.NameInMap("path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("readOnly")
        private Boolean readOnly;

        @com.aliyun.core.annotation.NameInMap("server")
        private String server;

        private AgenticFsMounts(Builder builder) {
            this.accessPointId = builder.accessPointId;
            this.fileSystemId = builder.fileSystemId;
            this.mountPath = builder.mountPath;
            this.path = builder.path;
            this.readOnly = builder.readOnly;
            this.server = builder.server;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AgenticFsMounts create() {
            return builder().build();
        }

        /**
         * @return accessPointId
         */
        public String getAccessPointId() {
            return this.accessPointId;
        }

        /**
         * @return fileSystemId
         */
        public String getFileSystemId() {
            return this.fileSystemId;
        }

        /**
         * @return mountPath
         */
        public String getMountPath() {
            return this.mountPath;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return readOnly
         */
        public Boolean getReadOnly() {
            return this.readOnly;
        }

        /**
         * @return server
         */
        public String getServer() {
            return this.server;
        }

        public static final class Builder {
            private String accessPointId; 
            private String fileSystemId; 
            private String mountPath; 
            private String path; 
            private Boolean readOnly; 
            private String server; 

            private Builder() {
            } 

            private Builder(AgenticFsMounts model) {
                this.accessPointId = model.accessPointId;
                this.fileSystemId = model.fileSystemId;
                this.mountPath = model.mountPath;
                this.path = model.path;
                this.readOnly = model.readOnly;
                this.server = model.server;
            } 

            /**
             * <p>The ID of the NAS access point. This field is optional and must be provided in pairs with fileSystemId. It must correspond to the server and is used for display during editing and RAM authorization.</p>
             * 
             * <strong>example:</strong>
             * <p>ap-0123456789abcdef0</p>
             */
            public Builder accessPointId(String accessPointId) {
                this.accessPointId = accessPointId;
                return this;
            }

            /**
             * <p>The ID of the NAS file system. This field is optional and must be provided in pairs with accessPointId. It must correspond to the server and is used for display during editing and RAM authorization.</p>
             * 
             * <strong>example:</strong>
             * <p>0123456789</p>
             */
            public Builder fileSystemId(String fileSystemId) {
                this.fileSystemId = fileSystemId;
                return this;
            }

            /**
             * <p>The absolute mount path in the container, such as /data/train. Mount targets must not be duplicated or form parent-child overrides, and must avoid platform-reserved directories.</p>
             * 
             * <strong>example:</strong>
             * <p>/mnt/agenticfs/data</p>
             */
            public Builder mountPath(String mountPath) {
                this.mountPath = mountPath;
                return this;
            }

            /**
             * <p>The existing non-empty relative directory under the access point. This field is required and validated by the backend for each mount item. Root directories, absolute paths, and parent directory segments are not allowed.</p>
             * 
             * <strong>example:</strong>
             * <p>workspace/data</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>Specifies whether to mount the directory in read-only mode. If omitted, the default value is false. This does not apply a read-only policy to the RAM role.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder readOnly(Boolean readOnly) {
                this.readOnly = readOnly;
                return this;
            }

            /**
             * <p>The domain name of the access point. This field is required and validated by the backend for each mount item. Do not include the protocol, port, or path. Use the DomainName value from the NAS ListAccessPoints response.</p>
             * 
             * <strong>example:</strong>
             * <p>ap-0123456789abcdef0.0123456789-vlm36.cn-hangzhou.nas.aliyuncs.com</p>
             */
            public Builder server(String server) {
                this.server = server;
                return this;
            }

            public AgenticFsMounts build() {
                return new AgenticFsMounts(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Bindings extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("resourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Bindings(Builder builder) {
            this.resourceId = builder.resourceId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Bindings create() {
            return builder().build();
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String resourceId; 
            private String type; 

            private Builder() {
            } 

            private Builder(Bindings model) {
                this.resourceId = model.resourceId;
                this.type = model.type;
            } 

            /**
             * <p>The ID of the context resource in the current workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>kb-example</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The context resource type.</p>
             * 
             * <strong>example:</strong>
             * <p>KNOWLEDGE_BASE</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Bindings build() {
                return new Bindings(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class ContextConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("bindings")
        private java.util.List<Bindings> bindings;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private ContextConfiguration(Builder builder) {
            this.bindings = builder.bindings;
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ContextConfiguration create() {
            return builder().build();
        }

        /**
         * @return bindings
         */
        public java.util.List<Bindings> getBindings() {
            return this.bindings;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private java.util.List<Bindings> bindings; 
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(ContextConfiguration model) {
                this.bindings = model.bindings;
                this.enabled = model.enabled;
            } 

            /**
             * <p>The context resource selection.</p>
             */
            public Builder bindings(java.util.List<Bindings> bindings) {
                this.bindings = bindings;
                return this;
            }

            /**
             * <p>Specifies whether to enable context resources.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public ContextConfiguration build() {
                return new ContextConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class TimePoints extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("maxInstances")
        @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
        private Integer maxInstances;

        @com.aliyun.core.annotation.NameInMap("minInstances")
        @com.aliyun.core.annotation.Validation(maximum = 100)
        private Integer minInstances;

        @com.aliyun.core.annotation.NameInMap("monthDays")
        private java.util.List<Integer> monthDays;

        @com.aliyun.core.annotation.NameInMap("time")
        private String time;

        @com.aliyun.core.annotation.NameInMap("weekdays")
        private java.util.List<Integer> weekdays;

        private TimePoints(Builder builder) {
            this.maxInstances = builder.maxInstances;
            this.minInstances = builder.minInstances;
            this.monthDays = builder.monthDays;
            this.time = builder.time;
            this.weekdays = builder.weekdays;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TimePoints create() {
            return builder().build();
        }

        /**
         * @return maxInstances
         */
        public Integer getMaxInstances() {
            return this.maxInstances;
        }

        /**
         * @return minInstances
         */
        public Integer getMinInstances() {
            return this.minInstances;
        }

        /**
         * @return monthDays
         */
        public java.util.List<Integer> getMonthDays() {
            return this.monthDays;
        }

        /**
         * @return time
         */
        public String getTime() {
            return this.time;
        }

        /**
         * @return weekdays
         */
        public java.util.List<Integer> getWeekdays() {
            return this.weekdays;
        }

        public static final class Builder {
            private Integer maxInstances; 
            private Integer minInstances; 
            private java.util.List<Integer> monthDays; 
            private String time; 
            private java.util.List<Integer> weekdays; 

            private Builder() {
            } 

            private Builder(TimePoints model) {
                this.maxInstances = model.maxInstances;
                this.minInstances = model.minInstances;
                this.monthDays = model.monthDays;
                this.time = model.time;
                this.weekdays = model.weekdays;
            } 

            /**
             * <p>The target maximum number of instances.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder maxInstances(Integer maxInstances) {
                this.maxInstances = maxInstances;
                return this;
            }

            /**
             * <p>The target minimum number of instances.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder minInstances(Integer minInstances) {
                this.minInstances = minInstances;
                return this;
            }

            /**
             * <p>The day of month list.</p>
             */
            public Builder monthDays(java.util.List<Integer> monthDays) {
                this.monthDays = monthDays;
                return this;
            }

            /**
             * <p>The trigger time.</p>
             * 
             * <strong>example:</strong>
             * <p>09:00:00</p>
             */
            public Builder time(String time) {
                this.time = time;
                return this;
            }

            /**
             * <p>The weekday list.</p>
             */
            public Builder weekdays(java.util.List<Integer> weekdays) {
                this.weekdays = weekdays;
                return this;
            }

            public TimePoints build() {
                return new TimePoints(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Policies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("endTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("priority")
        private Integer priority;

        @com.aliyun.core.annotation.NameInMap("repeat")
        private String repeat;

        @com.aliyun.core.annotation.NameInMap("startTime")
        private String startTime;

        @com.aliyun.core.annotation.NameInMap("timePoints")
        private java.util.List<TimePoints> timePoints;

        @com.aliyun.core.annotation.NameInMap("timeZone")
        private String timeZone;

        @com.aliyun.core.annotation.NameInMap("validity")
        private String validity;

        private Policies(Builder builder) {
            this.endTime = builder.endTime;
            this.id = builder.id;
            this.priority = builder.priority;
            this.repeat = builder.repeat;
            this.startTime = builder.startTime;
            this.timePoints = builder.timePoints;
            this.timeZone = builder.timeZone;
            this.validity = builder.validity;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Policies create() {
            return builder().build();
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        /**
         * @return repeat
         */
        public String getRepeat() {
            return this.repeat;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        /**
         * @return timePoints
         */
        public java.util.List<TimePoints> getTimePoints() {
            return this.timePoints;
        }

        /**
         * @return timeZone
         */
        public String getTimeZone() {
            return this.timeZone;
        }

        /**
         * @return validity
         */
        public String getValidity() {
            return this.validity;
        }

        public static final class Builder {
            private String endTime; 
            private String id; 
            private Integer priority; 
            private String repeat; 
            private String startTime; 
            private java.util.List<TimePoints> timePoints; 
            private String timeZone; 
            private String validity; 

            private Builder() {
            } 

            private Builder(Policies model) {
                this.endTime = model.endTime;
                this.id = model.id;
                this.priority = model.priority;
                this.repeat = model.repeat;
                this.startTime = model.startTime;
                this.timePoints = model.timePoints;
                this.timeZone = model.timeZone;
                this.validity = model.validity;
            } 

            /**
             * <p>The end time of the validity period.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T00:00:00</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The policy identifier.</p>
             * 
             * <strong>example:</strong>
             * <p>policy-weekday</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The policy priority.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The repeat cycle.</p>
             * 
             * <strong>example:</strong>
             * <p>weekly</p>
             */
            public Builder repeat(String repeat) {
                this.repeat = repeat;
                return this;
            }

            /**
             * <p>The start time of the validity period.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-01T00:00:00</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The cycle trigger time points.</p>
             */
            public Builder timePoints(java.util.List<TimePoints> timePoints) {
                this.timePoints = timePoints;
                return this;
            }

            /**
             * <p>The policy time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>Asia/Shanghai</p>
             */
            public Builder timeZone(String timeZone) {
                this.timeZone = timeZone;
                return this;
            }

            /**
             * <p>The policy validity period type.</p>
             * 
             * <strong>example:</strong>
             * <p>range</p>
             */
            public Builder validity(String validity) {
                this.validity = validity;
                return this;
            }

            public Policies build() {
                return new Policies(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class DynamicPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("policies")
        private java.util.List<Policies> policies;

        private DynamicPolicy(Builder builder) {
            this.enabled = builder.enabled;
            this.policies = builder.policies;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DynamicPolicy create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return policies
         */
        public java.util.List<Policies> getPolicies() {
            return this.policies;
        }

        public static final class Builder {
            private Boolean enabled; 
            private java.util.List<Policies> policies; 

            private Builder() {
            } 

            private Builder(DynamicPolicy model) {
                this.enabled = model.enabled;
                this.policies = model.policies;
            } 

            /**
             * <p>Specifies whether to enable the dynamic policy.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The complete list of dynamic policies.</p>
             */
            public Builder policies(java.util.List<Policies> policies) {
                this.policies = policies;
                return this;
            }

            public DynamicPolicy build() {
                return new DynamicPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class DefaultEndpointElasticityPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dynamicPolicy")
        private DynamicPolicy dynamicPolicy;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("maxSandboxCount")
        @com.aliyun.core.annotation.Validation(maximum = 100)
        private Integer maxSandboxCount;

        @com.aliyun.core.annotation.NameInMap("minIdleSessions")
        private Integer minIdleSessions;

        @com.aliyun.core.annotation.NameInMap("minSandboxCount")
        @com.aliyun.core.annotation.Validation(maximum = 100)
        private Integer minSandboxCount;

        @com.aliyun.core.annotation.NameInMap("scalingMode")
        private String scalingMode;

        private DefaultEndpointElasticityPolicy(Builder builder) {
            this.dynamicPolicy = builder.dynamicPolicy;
            this.enabled = builder.enabled;
            this.maxSandboxCount = builder.maxSandboxCount;
            this.minIdleSessions = builder.minIdleSessions;
            this.minSandboxCount = builder.minSandboxCount;
            this.scalingMode = builder.scalingMode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DefaultEndpointElasticityPolicy create() {
            return builder().build();
        }

        /**
         * @return dynamicPolicy
         */
        public DynamicPolicy getDynamicPolicy() {
            return this.dynamicPolicy;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return maxSandboxCount
         */
        public Integer getMaxSandboxCount() {
            return this.maxSandboxCount;
        }

        /**
         * @return minIdleSessions
         */
        public Integer getMinIdleSessions() {
            return this.minIdleSessions;
        }

        /**
         * @return minSandboxCount
         */
        public Integer getMinSandboxCount() {
            return this.minSandboxCount;
        }

        /**
         * @return scalingMode
         */
        public String getScalingMode() {
            return this.scalingMode;
        }

        public static final class Builder {
            private DynamicPolicy dynamicPolicy; 
            private Boolean enabled; 
            private Integer maxSandboxCount; 
            private Integer minIdleSessions; 
            private Integer minSandboxCount; 
            private String scalingMode; 

            private Builder() {
            } 

            private Builder(DefaultEndpointElasticityPolicy model) {
                this.dynamicPolicy = model.dynamicPolicy;
                this.enabled = model.enabled;
                this.maxSandboxCount = model.maxSandboxCount;
                this.minIdleSessions = model.minIdleSessions;
                this.minSandboxCount = model.minSandboxCount;
                this.scalingMode = model.scalingMode;
            } 

            /**
             * <p>The dynamic policy configurations.</p>
             */
            public Builder dynamicPolicy(DynamicPolicy dynamicPolicy) {
                this.dynamicPolicy = dynamicPolicy;
                return this;
            }

            /**
             * <p>Specifies whether to enable the automatic elasticity mode.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The reserved maximum number of base instances.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder maxSandboxCount(Integer maxSandboxCount) {
                this.maxSandboxCount = maxSandboxCount;
                return this;
            }

            /**
             * <p>The minimum number of idle sessions.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder minIdleSessions(Integer minIdleSessions) {
                this.minIdleSessions = minIdleSessions;
                return this;
            }

            /**
             * <p>The reserved minimum number of base instances.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder minSandboxCount(Integer minSandboxCount) {
                this.minSandboxCount = minSandboxCount;
                return this;
            }

            /**
             * <p>The endpoint elasticity type.</p>
             * 
             * <strong>example:</strong>
             * <p>SESSION_WATERLINE</p>
             */
            public Builder scalingMode(String scalingMode) {
                this.scalingMode = scalingMode;
                return this;
            }

            public DefaultEndpointElasticityPolicy build() {
                return new DefaultEndpointElasticityPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class CredentialReferences extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("credentialId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String credentialId;

        private CredentialReferences(Builder builder) {
            this.credentialId = builder.credentialId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CredentialReferences create() {
            return builder().build();
        }

        /**
         * @return credentialId
         */
        public String getCredentialId() {
            return this.credentialId;
        }

        public static final class Builder {
            private String credentialId; 

            private Builder() {
            } 

            private Builder(CredentialReferences model) {
                this.credentialId = model.credentialId;
            } 

            /**
             * <p>The ID of the credential.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>cred-1</p>
             */
            public Builder credentialId(String credentialId) {
                this.credentialId = credentialId;
                return this;
            }

            public CredentialReferences build() {
                return new CredentialReferences(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Variables extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("value")
        @com.aliyun.core.annotation.Validation(required = true)
        private String value;

        private Variables(Builder builder) {
            this.name = builder.name;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Variables create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String name; 
            private String value; 

            private Builder() {
            } 

            private Builder(Variables model) {
                this.name = model.name;
                this.value = model.value;
            } 

            /**
             * <p>The name of the environment variable.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>API_KEY</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The value of the environment variable.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>sk-xxxx</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Variables build() {
                return new Variables(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Environment extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("credentialReferences")
        private java.util.List<CredentialReferences> credentialReferences;

        @com.aliyun.core.annotation.NameInMap("variables")
        private java.util.List<Variables> variables;

        private Environment(Builder builder) {
            this.credentialReferences = builder.credentialReferences;
            this.variables = builder.variables;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Environment create() {
            return builder().build();
        }

        /**
         * @return credentialReferences
         */
        public java.util.List<CredentialReferences> getCredentialReferences() {
            return this.credentialReferences;
        }

        /**
         * @return variables
         */
        public java.util.List<Variables> getVariables() {
            return this.variables;
        }

        public static final class Builder {
            private java.util.List<CredentialReferences> credentialReferences; 
            private java.util.List<Variables> variables; 

            private Builder() {
            } 

            private Builder(Environment model) {
                this.credentialReferences = model.credentialReferences;
                this.variables = model.variables;
            } 

            /**
             * <p>The list of credential references.</p>
             */
            public Builder credentialReferences(java.util.List<CredentialReferences> credentialReferences) {
                this.credentialReferences = credentialReferences;
                return this;
            }

            /**
             * <p>The list of environment variables.</p>
             */
            public Builder variables(java.util.List<Variables> variables) {
                this.variables = variables;
                return this;
            }

            public Environment build() {
                return new Environment(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Configuration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("connectorServiceAccountKey")
        private String connectorServiceAccountKey;

        @com.aliyun.core.annotation.NameInMap("connectorServiceAccountName")
        private String connectorServiceAccountName;

        private Configuration(Builder builder) {
            this.connectorServiceAccountKey = builder.connectorServiceAccountKey;
            this.connectorServiceAccountName = builder.connectorServiceAccountName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Configuration create() {
            return builder().build();
        }

        /**
         * @return connectorServiceAccountKey
         */
        public String getConnectorServiceAccountKey() {
            return this.connectorServiceAccountKey;
        }

        /**
         * @return connectorServiceAccountName
         */
        public String getConnectorServiceAccountName() {
            return this.connectorServiceAccountName;
        }

        public static final class Builder {
            private String connectorServiceAccountKey; 
            private String connectorServiceAccountName; 

            private Builder() {
            } 

            private Builder(Configuration model) {
                this.connectorServiceAccountKey = model.connectorServiceAccountKey;
                this.connectorServiceAccountName = model.connectorServiceAccountName;
            } 

            /**
             * <p>The ID of the account key record in the qodercli connector. You can query this ID by calling the ListConnectors operation. Do not use the original key. This field can be omitted if there is only one record, but must be specified if there are multiple records. Leave this field empty for qwenpaw.</p>
             * 
             * <strong>example:</strong>
             * <p>key-example</p>
             */
            public Builder connectorServiceAccountKey(String connectorServiceAccountKey) {
                this.connectorServiceAccountKey = connectorServiceAccountKey;
                return this;
            }

            /**
             * <p>The name of the connector account bound to qodercli. Leave this field empty for qwenpaw.</p>
             * 
             * <strong>example:</strong>
             * <p>my-connector-key</p>
             */
            public Builder connectorServiceAccountName(String connectorServiceAccountName) {
                this.connectorServiceAccountName = connectorServiceAccountName;
                return this;
            }

            public Configuration build() {
                return new Configuration(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Harness extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("configuration")
        private Configuration configuration;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Harness(Builder builder) {
            this.configuration = builder.configuration;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Harness create() {
            return builder().build();
        }

        /**
         * @return configuration
         */
        public Configuration getConfiguration() {
            return this.configuration;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Configuration configuration; 
            private String type; 

            private Builder() {
            } 

            private Builder(Harness model) {
                this.configuration = model.configuration;
                this.type = model.type;
            } 

            /**
             * <p>The runtime framework configuration.</p>
             */
            public Builder configuration(Configuration configuration) {
                this.configuration = configuration;
                return this;
            }

            /**
             * <p>The type of the runtime framework. This field is required when the harness object is provided. Valid values are qwenpaw and qodercli.</p>
             * 
             * <strong>example:</strong>
             * <p>qodercli</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Harness build() {
                return new Harness(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class AskUser extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private AskUser(Builder builder) {
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AskUser create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(AskUser model) {
                this.enabled = model.enabled;
            } 

            /**
             * <p>Specifies whether to allow the agent to confirm details or collect required information through a form when executing a task. A value of true indicates that the feature is enabled, and a value of false indicates that the feature is explicitly disabled. If the field is missing or set to null, it indicates that the feature is not specified, which is not equivalent to false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public AskUser build() {
                return new AskUser(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Hitl extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("askUser")
        private AskUser askUser;

        private Hitl(Builder builder) {
            this.askUser = builder.askUser;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Hitl create() {
            return builder().build();
        }

        /**
         * @return askUser
         */
        public AskUser getAskUser() {
            return this.askUser;
        }

        public static final class Builder {
            private AskUser askUser; 

            private Builder() {
            } 

            private Builder(Hitl model) {
                this.askUser = model.askUser;
            } 

            /**
             * <p>The optional agent question configurations. An empty object or null is allowed. The default value of <code>enabled</code> is not automatically populated.</p>
             */
            public Builder askUser(AskUser askUser) {
                this.askUser = askUser;
                return this;
            }

            public Hitl build() {
                return new Hitl(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Mapping extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agentId")
        @com.aliyun.core.annotation.Validation(maxLength = 256)
        private String agentId;

        @com.aliyun.core.annotation.NameInMap("sessionId")
        @com.aliyun.core.annotation.Validation(maxLength = 256)
        private String sessionId;

        @com.aliyun.core.annotation.NameInMap("teamId")
        @com.aliyun.core.annotation.Validation(maxLength = 256)
        private String teamId;

        @com.aliyun.core.annotation.NameInMap("userId")
        @com.aliyun.core.annotation.Validation(maxLength = 256)
        private String userId;

        private Mapping(Builder builder) {
            this.agentId = builder.agentId;
            this.sessionId = builder.sessionId;
            this.teamId = builder.teamId;
            this.userId = builder.userId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Mapping create() {
            return builder().build();
        }

        /**
         * @return agentId
         */
        public String getAgentId() {
            return this.agentId;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        /**
         * @return teamId
         */
        public String getTeamId() {
            return this.teamId;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        public static final class Builder {
            private String agentId; 
            private String sessionId; 
            private String teamId; 
            private String userId; 

            private Builder() {
            } 

            private Builder(Mapping model) {
                this.agentId = model.agentId;
                this.sessionId = model.sessionId;
                this.teamId = model.teamId;
                this.userId = model.userId;
            } 

            /**
             * <p>The optional single-value JSONPath that starts with <code>$</code> and is up to 256 bytes in length. It is used to extract the <code>agentId</code> for memory isolation from the request body. If it is not configured or does not match, it is omitted.</p>
             * 
             * <strong>example:</strong>
             * <p>$.forwardedProps.customer.agentId</p>
             */
            public Builder agentId(String agentId) {
                this.agentId = agentId;
                return this;
            }

            /**
             * <p>The reserved field that is not consumed by the current runtime. The <code>sessionId</code> is automatically managed by the system. This is an optional single-value JSONPath that starts with <code>$</code> and is up to 256 bytes in length. The control plane validates the format, retains the storage and return values, and does not project it to the runtime configurations.</p>
             * 
             * <strong>example:</strong>
             * <p>$.threadId</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            /**
             * <p>The optional single-value JSONPath that starts with <code>$</code> and is up to 256 bytes in length. It is used to extract the <code>teamId</code> for memory isolation from the request body. If it is not configured or does not match, it is omitted.</p>
             * 
             * <strong>example:</strong>
             * <p>$.forwardedProps.customer.teamId</p>
             */
            public Builder teamId(String teamId) {
                this.teamId = teamId;
                return this;
            }

            /**
             * <p>The optional single-value JSONPath that starts with <code>$</code> and is up to 256 bytes in length. It is used to extract the <code>userId</code> for memory isolation from the request body. If it is not configured or does not match, it is omitted.</p>
             * 
             * <strong>example:</strong>
             * <p>$.forwardedProps.customer.uid</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            public Mapping build() {
                return new Mapping(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Scope extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mapping")
        private Mapping mapping;

        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        private Scope(Builder builder) {
            this.mapping = builder.mapping;
            this.mode = builder.mode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Scope create() {
            return builder().build();
        }

        /**
         * @return mapping
         */
        public Mapping getMapping() {
            return this.mapping;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        public static final class Builder {
            private Mapping mapping; 
            private String mode; 

            private Builder() {
            } 

            private Builder(Scope model) {
                this.mapping = model.mapping;
                this.mode = model.mode;
            } 

            /**
             * <p>This parameter is valid only when <code>mode</code> is set to <code>custom_mapping</code>. It is prohibited to pass this parameter in other modes, including <code>custom</code>. It extracts <code>agentId</code>, <code>userId</code>, and <code>teamId</code> from the request body by using a single-value JSONPath. <code>sessionId</code> is a reserved field, is not consumed by the current runtime, and is automatically managed by the system. If this parameter is omitted, set to null, or set to <code>{}</code>, the default <code>none</code> mode is used.</p>
             */
            public Builder mapping(Mapping mapping) {
                this.mapping = mapping;
                return this;
            }

            /**
             * <p>The memory scope policy mode. Valid values: <code>none</code> (default mode), <code>agent_identity</code> (user authentication), <code>appflow</code> (IM integration), <code>custom</code> (explicit parameter passing), and <code>custom_mapping</code> (parameter specification).</p>
             * 
             * <strong>example:</strong>
             * <p>custom</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            public Scope build() {
                return new Scope(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Memory extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("scope")
        private Scope scope;

        private Memory(Builder builder) {
            this.scope = builder.scope;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Memory create() {
            return builder().build();
        }

        /**
         * @return scope
         */
        public Scope getScope() {
            return this.scope;
        }

        public static final class Builder {
            private Scope scope; 

            private Builder() {
            } 

            private Builder(Memory model) {
                this.scope = model.scope;
            } 

            /**
             * <p>The memory scope configurations for the managed agent, which are projected to <code>spec.memory.scope</code> in <code>agent.yaml</code>.</p>
             */
            public Builder scope(Scope scope) {
                this.scope = scope;
                return this;
            }

            public Memory build() {
                return new Memory(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Quota extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("limitType")
        private String limitType;

        @com.aliyun.core.annotation.NameInMap("periodType")
        private String periodType;

        @com.aliyun.core.annotation.NameInMap("usageLimit")
        private Long usageLimit;

        private Quota(Builder builder) {
            this.enabled = builder.enabled;
            this.limitType = builder.limitType;
            this.periodType = builder.periodType;
            this.usageLimit = builder.usageLimit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Quota create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return limitType
         */
        public String getLimitType() {
            return this.limitType;
        }

        /**
         * @return periodType
         */
        public String getPeriodType() {
            return this.periodType;
        }

        /**
         * @return usageLimit
         */
        public Long getUsageLimit() {
            return this.usageLimit;
        }

        public static final class Builder {
            private Boolean enabled; 
            private String limitType; 
            private String periodType; 
            private Long usageLimit; 

            private Builder() {
            } 

            private Builder(Quota model) {
                this.enabled = model.enabled;
                this.limitType = model.limitType;
                this.periodType = model.periodType;
                this.usageLimit = model.usageLimit;
            } 

            /**
             * <p>Specifies whether to enable the token quota. If not specified, the default value is true. If set to false, the quota is disabled and existing quota rules are deleted.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The quota limit type. This field is required and validated by the backend when the quota is enabled. Fixed value: token.</p>
             * 
             * <strong>example:</strong>
             * <p>token</p>
             */
            public Builder limitType(String limitType) {
                this.limitType = limitType;
                return this;
            }

            /**
             * <p>The statistical period for the quota. This field is required and validated by the backend when the quota is enabled. Valid values: day (daily) and month (monthly).</p>
             * 
             * <strong>example:</strong>
             * <p>day</p>
             */
            public Builder periodType(String periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>The maximum number of tokens allowed to be consumed in a single period. This field is required and validated by the backend when the quota is enabled. The value must be greater than 0.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000</p>
             */
            public Builder usageLimit(Long usageLimit) {
                this.usageLimit = usageLimit;
                return this;
            }

            public Quota build() {
                return new Quota(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Model extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("modelConnectionId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String modelConnectionId;

        @com.aliyun.core.annotation.NameInMap("modelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("quota")
        private Quota quota;

        @com.aliyun.core.annotation.NameInMap("thinkingLevel")
        private String thinkingLevel;

        private Model(Builder builder) {
            this.modelConnectionId = builder.modelConnectionId;
            this.modelName = builder.modelName;
            this.quota = builder.quota;
            this.thinkingLevel = builder.thinkingLevel;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Model create() {
            return builder().build();
        }

        /**
         * @return modelConnectionId
         */
        public String getModelConnectionId() {
            return this.modelConnectionId;
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return quota
         */
        public Quota getQuota() {
            return this.quota;
        }

        /**
         * @return thinkingLevel
         */
        public String getThinkingLevel() {
            return this.thinkingLevel;
        }

        public static final class Builder {
            private String modelConnectionId; 
            private String modelName; 
            private Quota quota; 
            private String thinkingLevel; 

            private Builder() {
            } 

            private Builder(Model model) {
                this.modelConnectionId = model.modelConnectionId;
                this.modelName = model.modelName;
                this.quota = model.quota;
                this.thinkingLevel = model.thinkingLevel;
            } 

            /**
             * <p>For qwenpaw, use the workspace model connection ID. For qodercli, use the available model identifier returned by the ListConnectorModels operation.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>mc-1</p>
             */
            public Builder modelConnectionId(String modelConnectionId) {
                this.modelConnectionId = modelConnectionId;
                return this;
            }

            /**
             * <p>For qwenpaw, use the name of the upstream model created under the model connection. This field is required for qwenpaw and can be omitted for qodercli.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen-max</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The model token quota configuration. If this field is not passed, no quota is configured.</p>
             */
            public Builder quota(Quota quota) {
                this.quota = quota;
                return this;
            }

            /**
             * <p>The thinking level.</p>
             * 
             * <strong>example:</strong>
             * <p>high</p>
             */
            public Builder thinkingLevel(String thinkingLevel) {
                this.thinkingLevel = thinkingLevel;
                return this;
            }

            public Model build() {
                return new Model(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class AccessInternet extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private AccessInternet(Builder builder) {
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessInternet create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(AccessInternet model) {
                this.enabled = model.enabled;
            } 

            /**
             * <p>Specifies whether to allow access to the Internet.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public AccessInternet build() {
                return new AccessInternet(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class AccessVpc extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private AccessVpc(Builder builder) {
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessVpc create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(AccessVpc model) {
                this.enabled = model.enabled;
            } 

            /**
             * <p>Specifies whether to allow access to the VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public AccessVpc build() {
                return new AccessVpc(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Network extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accessInternet")
        private AccessInternet accessInternet;

        @com.aliyun.core.annotation.NameInMap("accessVpc")
        private AccessVpc accessVpc;

        private Network(Builder builder) {
            this.accessInternet = builder.accessInternet;
            this.accessVpc = builder.accessVpc;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Network create() {
            return builder().build();
        }

        /**
         * @return accessInternet
         */
        public AccessInternet getAccessInternet() {
            return this.accessInternet;
        }

        /**
         * @return accessVpc
         */
        public AccessVpc getAccessVpc() {
            return this.accessVpc;
        }

        public static final class Builder {
            private AccessInternet accessInternet; 
            private AccessVpc accessVpc; 

            private Builder() {
            } 

            private Builder(Network model) {
                this.accessInternet = model.accessInternet;
                this.accessVpc = model.accessVpc;
            } 

            /**
             * <p>The public network access configuration.</p>
             */
            public Builder accessInternet(AccessInternet accessInternet) {
                this.accessInternet = accessInternet;
                return this;
            }

            /**
             * <p>The VPC access configuration.</p>
             */
            public Builder accessVpc(AccessVpc accessVpc) {
                this.accessVpc = accessVpc;
                return this;
            }

            public Network build() {
                return new Network(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class OssMounts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("bucketName")
        private String bucketName;

        @com.aliyun.core.annotation.NameInMap("mountPath")
        private String mountPath;

        @com.aliyun.core.annotation.NameInMap("path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("readOnly")
        private Boolean readOnly;

        private OssMounts(Builder builder) {
            this.bucketName = builder.bucketName;
            this.mountPath = builder.mountPath;
            this.path = builder.path;
            this.readOnly = builder.readOnly;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OssMounts create() {
            return builder().build();
        }

        /**
         * @return bucketName
         */
        public String getBucketName() {
            return this.bucketName;
        }

        /**
         * @return mountPath
         */
        public String getMountPath() {
            return this.mountPath;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return readOnly
         */
        public Boolean getReadOnly() {
            return this.readOnly;
        }

        public static final class Builder {
            private String bucketName; 
            private String mountPath; 
            private String path; 
            private Boolean readOnly; 

            private Builder() {
            } 

            private Builder(OssMounts model) {
                this.bucketName = model.bucketName;
                this.mountPath = model.mountPath;
                this.path = model.path;
                this.readOnly = model.readOnly;
            } 

            /**
             * <p>The name of the OSS bucket. This parameter is required for each mount item and is validated by the backend.</p>
             * 
             * <strong>example:</strong>
             * <p>bucket-001</p>
             */
            public Builder bucketName(String bucketName) {
                this.bucketName = bucketName;
                return this;
            }

            /**
             * <p>The absolute mount path in the container, such as /data/train. Mount targets must not be duplicated or form parent-child overrides, and must avoid platform-reserved directories.</p>
             * 
             * <strong>example:</strong>
             * <p>/mnt/oss/datasets</p>
             */
            public Builder mountPath(String mountPath) {
                this.mountPath = mountPath;
                return this;
            }

            /**
             * <p>The non-empty relative object directory prefix in the bucket. This parameter is required for each mount item.</p>
             * 
             * <strong>example:</strong>
             * <p>datasets</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>Specifies whether to mount the directory in read-only mode. Default value: false.</p>
             */
            public Builder readOnly(Boolean readOnly) {
                this.readOnly = readOnly;
                return this;
            }

            public OssMounts build() {
                return new OssMounts(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class PromptVariables extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("defaultValue")
        private String defaultValue;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private PromptVariables(Builder builder) {
            this.defaultValue = builder.defaultValue;
            this.description = builder.description;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PromptVariables create() {
            return builder().build();
        }

        /**
         * @return defaultValue
         */
        public String getDefaultValue() {
            return this.defaultValue;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String defaultValue; 
            private String description; 
            private String name; 

            private Builder() {
            } 

            private Builder(PromptVariables model) {
                this.defaultValue = model.defaultValue;
                this.description = model.description;
                this.name = model.name;
            } 

            /**
             * <p>The default value.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder defaultValue(String defaultValue) {
                this.defaultValue = defaultValue;
                return this;
            }

            /**
             * <p>The variable description.</p>
             * 
             * <strong>example:</strong>
             * <p>desc</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The variable name.</p>
             * 
             * <strong>example:</strong>
             * <p>brand</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public PromptVariables build() {
                return new PromptVariables(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Compute extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("computeClass")
        @com.aliyun.core.annotation.Validation(required = true)
        private String computeClass;

        private Compute(Builder builder) {
            this.computeClass = builder.computeClass;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Compute create() {
            return builder().build();
        }

        /**
         * @return computeClass
         */
        public String getComputeClass() {
            return this.computeClass;
        }

        public static final class Builder {
            private String computeClass; 

            private Builder() {
            } 

            private Builder(Compute model) {
                this.computeClass = model.computeClass;
            } 

            /**
             * <p>The compute specifications.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>STANDARD</p>
             */
            public Builder computeClass(String computeClass) {
                this.computeClass = computeClass;
                return this;
            }

            public Compute build() {
                return new Compute(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Hpa extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("maxConcurrentSessionsPerSandbox")
        @com.aliyun.core.annotation.Validation(maximum = 2147483647, minimum = 1)
        private Integer maxConcurrentSessionsPerSandbox;

        @com.aliyun.core.annotation.NameInMap("maxSandboxCount")
        private Integer maxSandboxCount;

        @com.aliyun.core.annotation.NameInMap("minSandboxCount")
        private Integer minSandboxCount;

        @com.aliyun.core.annotation.NameInMap("sessionTtlSeconds")
        @com.aliyun.core.annotation.Validation(maximum = 2147483647, minimum = 1)
        private Integer sessionTtlSeconds;

        private Hpa(Builder builder) {
            this.enabled = builder.enabled;
            this.maxConcurrentSessionsPerSandbox = builder.maxConcurrentSessionsPerSandbox;
            this.maxSandboxCount = builder.maxSandboxCount;
            this.minSandboxCount = builder.minSandboxCount;
            this.sessionTtlSeconds = builder.sessionTtlSeconds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Hpa create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return maxConcurrentSessionsPerSandbox
         */
        public Integer getMaxConcurrentSessionsPerSandbox() {
            return this.maxConcurrentSessionsPerSandbox;
        }

        /**
         * @return maxSandboxCount
         */
        public Integer getMaxSandboxCount() {
            return this.maxSandboxCount;
        }

        /**
         * @return minSandboxCount
         */
        public Integer getMinSandboxCount() {
            return this.minSandboxCount;
        }

        /**
         * @return sessionTtlSeconds
         */
        public Integer getSessionTtlSeconds() {
            return this.sessionTtlSeconds;
        }

        public static final class Builder {
            private Boolean enabled; 
            private Integer maxConcurrentSessionsPerSandbox; 
            private Integer maxSandboxCount; 
            private Integer minSandboxCount; 
            private Integer sessionTtlSeconds; 

            private Builder() {
            } 

            private Builder(Hpa model) {
                this.enabled = model.enabled;
                this.maxConcurrentSessionsPerSandbox = model.maxConcurrentSessionsPerSandbox;
                this.maxSandboxCount = model.maxSandboxCount;
                this.minSandboxCount = model.minSandboxCount;
                this.sessionTtlSeconds = model.sessionTtlSeconds;
            } 

            /**
             * <p>Specifies whether to enable elastic scaling. Default value: false.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The maximum number of concurrent sessions allowed per instance. Valid values: 1 to 20. Default value: 20.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder maxConcurrentSessionsPerSandbox(Integer maxConcurrentSessionsPerSandbox) {
                this.maxConcurrentSessionsPerSandbox = maxConcurrentSessionsPerSandbox;
                return this;
            }

            /**
             * <p>The maximum number of instances. Valid values: 0 to 100. Default value: 10. The value cannot be less than minSandboxCount.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder maxSandboxCount(Integer maxSandboxCount) {
                this.maxSandboxCount = maxSandboxCount;
                return this;
            }

            /**
             * <p>The minimum number of instances. Valid values: 0 to 100. Default value: 1. The value cannot be greater than maxSandboxCount.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder minSandboxCount(Integer minSandboxCount) {
                this.minSandboxCount = minSandboxCount;
                return this;
            }

            /**
             * <p>The maximum idle time for a session, in seconds. Valid values: 60 to 86400. Default value: 600.</p>
             * 
             * <strong>example:</strong>
             * <p>3600</p>
             */
            public Builder sessionTtlSeconds(Integer sessionTtlSeconds) {
                this.sessionTtlSeconds = sessionTtlSeconds;
                return this;
            }

            public Hpa build() {
                return new Hpa(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class SessionPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("headerName")
        private String headerName;

        @com.aliyun.core.annotation.NameInMap("type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private SessionPolicy(Builder builder) {
            this.headerName = builder.headerName;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SessionPolicy create() {
            return builder().build();
        }

        /**
         * @return headerName
         */
        public String getHeaderName() {
            return this.headerName;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String headerName; 
            private String type; 

            private Builder() {
            } 

            private Builder(SessionPolicy model) {
                this.headerName = model.headerName;
                this.type = model.type;
            } 

            /**
             * <p>The name of the request header for session identification. This parameter is required when type is set to ISOLATED_HEADER_FIELD and must be a valid HTTP request header name. Do not specify this parameter for other policies.</p>
             * 
             * <strong>example:</strong>
             * <p>X-Session-Id</p>
             */
            public Builder headerName(String headerName) {
                this.headerName = headerName;
                return this;
            }

            /**
             * <p>The type of the session policy.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>DISABLED</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public SessionPolicy build() {
                return new SessionPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Runtime extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("compute")
        @com.aliyun.core.annotation.Validation(required = true)
        private Compute compute;

        @com.aliyun.core.annotation.NameInMap("hpa")
        private Hpa hpa;

        @com.aliyun.core.annotation.NameInMap("sessionPolicy")
        @com.aliyun.core.annotation.Validation(required = true)
        private SessionPolicy sessionPolicy;

        private Runtime(Builder builder) {
            this.compute = builder.compute;
            this.hpa = builder.hpa;
            this.sessionPolicy = builder.sessionPolicy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Runtime create() {
            return builder().build();
        }

        /**
         * @return compute
         */
        public Compute getCompute() {
            return this.compute;
        }

        /**
         * @return hpa
         */
        public Hpa getHpa() {
            return this.hpa;
        }

        /**
         * @return sessionPolicy
         */
        public SessionPolicy getSessionPolicy() {
            return this.sessionPolicy;
        }

        public static final class Builder {
            private Compute compute; 
            private Hpa hpa; 
            private SessionPolicy sessionPolicy; 

            private Builder() {
            } 

            private Builder(Runtime model) {
                this.compute = model.compute;
                this.hpa = model.hpa;
                this.sessionPolicy = model.sessionPolicy;
            } 

            /**
             * <p>The compute configuration.</p>
             * <p>This parameter is required.</p>
             */
            public Builder compute(Compute compute) {
                this.compute = compute;
                return this;
            }

            /**
             * <p>The elasticity and session configuration. Omitted fields use default values. To retain the original policy during an update, submit the complete hpa object or omit the entire runtime object.</p>
             */
            public Builder hpa(Hpa hpa) {
                this.hpa = hpa;
                return this;
            }

            /**
             * <p>The session policy configuration.</p>
             * <p>This parameter is required.</p>
             */
            public Builder sessionPolicy(SessionPolicy sessionPolicy) {
                this.sessionPolicy = sessionPolicy;
                return this;
            }

            public Runtime build() {
                return new Runtime(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class VersionSelector extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private VersionSelector(Builder builder) {
            this.type = builder.type;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VersionSelector create() {
            return builder().build();
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String type; 
            private String value; 

            private Builder() {
            } 

            private Builder(VersionSelector model) {
                this.type = model.type;
                this.value = model.value;
            } 

            /**
             * <p>The type of the version selector. LABEL selects by tag, and VERSION selects by specific version.</p>
             * 
             * <strong>example:</strong>
             * <p>LABEL</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The value of the selector. For LABEL, this is the tag name, such as latest. For VERSION, this is the specific version number.</p>
             * 
             * <strong>example:</strong>
             * <p>latest</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public VersionSelector build() {
                return new VersionSelector(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Skills extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("sourceType")
        private String sourceType;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        @com.aliyun.core.annotation.NameInMap("versionSelector")
        private VersionSelector versionSelector;

        private Skills(Builder builder) {
            this.name = builder.name;
            this.sourceType = builder.sourceType;
            this.version = builder.version;
            this.versionSelector = builder.versionSelector;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Skills create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * @return versionSelector
         */
        public VersionSelector getVersionSelector() {
            return this.versionSelector;
        }

        public static final class Builder {
            private String name; 
            private String sourceType; 
            private String version; 
            private VersionSelector versionSelector; 

            private Builder() {
            } 

            private Builder(Skills model) {
                this.name = model.name;
                this.sourceType = model.sourceType;
                this.version = model.version;
                this.versionSelector = model.versionSelector;
            } 

            /**
             * <p>The name of the skill.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>code-analysis</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The source type of the skill. REFERENCE references an AI Registry asset, and STATIC is statically provided with the deployment artifact.</p>
             * 
             * <strong>example:</strong>
             * <p>REFERENCE</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            /**
             * <p>The skill version field for backward compatibility with legacy requests. For new requests, use sourceType and versionSelector. Do not submit this field in combination with sourceType.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0.0</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            /**
             * <p>The version selector for the skill reference. Supports LABEL for tags and VERSION for specific versions. If omitted, LABEL/latest is used. Selectors are not provided for STATIC sources.</p>
             */
            public Builder versionSelector(VersionSelector versionSelector) {
                this.versionSelector = versionSelector;
                return this;
            }

            public Skills build() {
                return new Skills(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class SubAgentsSkills extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        private SubAgentsSkills(Builder builder) {
            this.name = builder.name;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SubAgentsSkills create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String name; 
            private String version; 

            private Builder() {
            } 

            private Builder(SubAgentsSkills model) {
                this.name = model.name;
                this.version = model.version;
            } 

            /**
             * <p>The name of the skill.</p>
             * 
             * <strong>example:</strong>
             * <p>web-search</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The version of the skill.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0.0</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public SubAgentsSkills build() {
                return new SubAgentsSkills(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class SubAgents extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("instruction")
        @com.aliyun.core.annotation.Validation(required = true)
        private String instruction;

        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("skills")
        private java.util.List<SubAgentsSkills> skills;

        private SubAgents(Builder builder) {
            this.instruction = builder.instruction;
            this.name = builder.name;
            this.skills = builder.skills;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SubAgents create() {
            return builder().build();
        }

        /**
         * @return instruction
         */
        public String getInstruction() {
            return this.instruction;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return skills
         */
        public java.util.List<SubAgentsSkills> getSkills() {
            return this.skills;
        }

        public static final class Builder {
            private String instruction; 
            private String name; 
            private java.util.List<SubAgentsSkills> skills; 

            private Builder() {
            } 

            private Builder(SubAgents model) {
                this.instruction = model.instruction;
                this.name = model.name;
                this.skills = model.skills;
            } 

            /**
             * <p>The instruction for the sub-agent.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Please review the code</p>
             */
            public Builder instruction(String instruction) {
                this.instruction = instruction;
                return this;
            }

            /**
             * <p>The name of the sub-agent.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>reviewer-agent</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The list of skills for the sub-agent.</p>
             */
            public Builder skills(java.util.List<SubAgentsSkills> skills) {
                this.skills = skills;
                return this;
            }

            public SubAgents build() {
                return new SubAgents(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class AiRegistry extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        private AiRegistry(Builder builder) {
            this.name = builder.name;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AiRegistry create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String name; 
            private String version; 

            private Builder() {
            } 

            private Builder(AiRegistry model) {
                this.name = model.name;
                this.version = model.version;
            } 

            /**
             * <p>The name of the template in the AI Registry.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>code-review-template</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The version of the template in the AI Registry.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0.0</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public AiRegistry build() {
                return new AiRegistry(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Template extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("aiRegistry")
        private AiRegistry aiRegistry;

        private Template(Builder builder) {
            this.aiRegistry = builder.aiRegistry;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Template create() {
            return builder().build();
        }

        /**
         * @return aiRegistry
         */
        public AiRegistry getAiRegistry() {
            return this.aiRegistry;
        }

        public static final class Builder {
            private AiRegistry aiRegistry; 

            private Builder() {
            } 

            private Builder(Template model) {
                this.aiRegistry = model.aiRegistry;
            } 

            /**
             * <p>The AI Registry template configuration.</p>
             */
            public Builder aiRegistry(AiRegistry aiRegistry) {
                this.aiRegistry = aiRegistry;
                return this;
            }

            public Template build() {
                return new Template(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class Tools extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private Tools(Builder builder) {
            this.name = builder.name;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tools create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String name; 
            private String type; 

            private Builder() {
            } 

            private Builder(Tools model) {
                this.name = model.name;
                this.type = model.type;
            } 

            /**
             * <p>The tool name.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>code-reviewer</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The tool type.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>MCP</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Tools build() {
                return new Tools(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateManagedAgentRequest} extends {@link TeaModel}
     *
     * <p>CreateManagedAgentRequest</p>
     */
    public static class CreateManagedAgentRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accessMode")
        private String accessMode;

        @com.aliyun.core.annotation.NameInMap("accessScope")
        private String accessScope;

        @com.aliyun.core.annotation.NameInMap("agenticFsMounts")
        private java.util.List<AgenticFsMounts> agenticFsMounts;

        @com.aliyun.core.annotation.NameInMap("contextConfiguration")
        private ContextConfiguration contextConfiguration;

        @com.aliyun.core.annotation.NameInMap("defaultEndpointElasticityPolicy")
        private DefaultEndpointElasticityPolicy defaultEndpointElasticityPolicy;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("environment")
        private Environment environment;

        @com.aliyun.core.annotation.NameInMap("harness")
        private Harness harness;

        @com.aliyun.core.annotation.NameInMap("hitl")
        private Hitl hitl;

        @com.aliyun.core.annotation.NameInMap("instruction")
        private String instruction;

        @com.aliyun.core.annotation.NameInMap("memory")
        private Memory memory;

        @com.aliyun.core.annotation.NameInMap("model")
        @com.aliyun.core.annotation.Validation(required = true)
        private Model model;

        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("network")
        private Network network;

        @com.aliyun.core.annotation.NameInMap("ossMounts")
        private java.util.List<OssMounts> ossMounts;

        @com.aliyun.core.annotation.NameInMap("promptVariables")
        private java.util.List<PromptVariables> promptVariables;

        @com.aliyun.core.annotation.NameInMap("runtime")
        @com.aliyun.core.annotation.Validation(required = true)
        private Runtime runtime;

        @com.aliyun.core.annotation.NameInMap("skills")
        private java.util.List<Skills> skills;

        @com.aliyun.core.annotation.NameInMap("subAgents")
        private java.util.List<SubAgents> subAgents;

        @com.aliyun.core.annotation.NameInMap("template")
        private Template template;

        @com.aliyun.core.annotation.NameInMap("tools")
        private java.util.List<Tools> tools;

        private CreateManagedAgentRequestBody(Builder builder) {
            this.accessMode = builder.accessMode;
            this.accessScope = builder.accessScope;
            this.agenticFsMounts = builder.agenticFsMounts;
            this.contextConfiguration = builder.contextConfiguration;
            this.defaultEndpointElasticityPolicy = builder.defaultEndpointElasticityPolicy;
            this.description = builder.description;
            this.environment = builder.environment;
            this.harness = builder.harness;
            this.hitl = builder.hitl;
            this.instruction = builder.instruction;
            this.memory = builder.memory;
            this.model = builder.model;
            this.name = builder.name;
            this.network = builder.network;
            this.ossMounts = builder.ossMounts;
            this.promptVariables = builder.promptVariables;
            this.runtime = builder.runtime;
            this.skills = builder.skills;
            this.subAgents = builder.subAgents;
            this.template = builder.template;
            this.tools = builder.tools;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateManagedAgentRequestBody create() {
            return builder().build();
        }

        /**
         * @return accessMode
         */
        public String getAccessMode() {
            return this.accessMode;
        }

        /**
         * @return accessScope
         */
        public String getAccessScope() {
            return this.accessScope;
        }

        /**
         * @return agenticFsMounts
         */
        public java.util.List<AgenticFsMounts> getAgenticFsMounts() {
            return this.agenticFsMounts;
        }

        /**
         * @return contextConfiguration
         */
        public ContextConfiguration getContextConfiguration() {
            return this.contextConfiguration;
        }

        /**
         * @return defaultEndpointElasticityPolicy
         */
        public DefaultEndpointElasticityPolicy getDefaultEndpointElasticityPolicy() {
            return this.defaultEndpointElasticityPolicy;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return environment
         */
        public Environment getEnvironment() {
            return this.environment;
        }

        /**
         * @return harness
         */
        public Harness getHarness() {
            return this.harness;
        }

        /**
         * @return hitl
         */
        public Hitl getHitl() {
            return this.hitl;
        }

        /**
         * @return instruction
         */
        public String getInstruction() {
            return this.instruction;
        }

        /**
         * @return memory
         */
        public Memory getMemory() {
            return this.memory;
        }

        /**
         * @return model
         */
        public Model getModel() {
            return this.model;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return network
         */
        public Network getNetwork() {
            return this.network;
        }

        /**
         * @return ossMounts
         */
        public java.util.List<OssMounts> getOssMounts() {
            return this.ossMounts;
        }

        /**
         * @return promptVariables
         */
        public java.util.List<PromptVariables> getPromptVariables() {
            return this.promptVariables;
        }

        /**
         * @return runtime
         */
        public Runtime getRuntime() {
            return this.runtime;
        }

        /**
         * @return skills
         */
        public java.util.List<Skills> getSkills() {
            return this.skills;
        }

        /**
         * @return subAgents
         */
        public java.util.List<SubAgents> getSubAgents() {
            return this.subAgents;
        }

        /**
         * @return template
         */
        public Template getTemplate() {
            return this.template;
        }

        /**
         * @return tools
         */
        public java.util.List<Tools> getTools() {
            return this.tools;
        }

        public static final class Builder {
            private String accessMode; 
            private String accessScope; 
            private java.util.List<AgenticFsMounts> agenticFsMounts; 
            private ContextConfiguration contextConfiguration; 
            private DefaultEndpointElasticityPolicy defaultEndpointElasticityPolicy; 
            private String description; 
            private Environment environment; 
            private Harness harness; 
            private Hitl hitl; 
            private String instruction; 
            private Memory memory; 
            private Model model; 
            private String name; 
            private Network network; 
            private java.util.List<OssMounts> ossMounts; 
            private java.util.List<PromptVariables> promptVariables; 
            private Runtime runtime; 
            private java.util.List<Skills> skills; 
            private java.util.List<SubAgents> subAgents; 
            private Template template; 
            private java.util.List<Tools> tools; 

            private Builder() {
            } 

            private Builder(CreateManagedAgentRequestBody model) {
                this.accessMode = model.accessMode;
                this.accessScope = model.accessScope;
                this.agenticFsMounts = model.agenticFsMounts;
                this.contextConfiguration = model.contextConfiguration;
                this.defaultEndpointElasticityPolicy = model.defaultEndpointElasticityPolicy;
                this.description = model.description;
                this.environment = model.environment;
                this.harness = model.harness;
                this.hitl = model.hitl;
                this.instruction = model.instruction;
                this.memory = model.memory;
                this.model = model.model;
                this.name = model.name;
                this.network = model.network;
                this.ossMounts = model.ossMounts;
                this.promptVariables = model.promptVariables;
                this.runtime = model.runtime;
                this.skills = model.skills;
                this.subAgents = model.subAgents;
                this.template = model.template;
                this.tools = model.tools;
            } 

            /**
             * <p>The inbound access mode.</p>
             * 
             * <strong>example:</strong>
             * <p>API_KEY</p>
             */
            public Builder accessMode(String accessMode) {
                this.accessMode = accessMode;
                return this;
            }

            /**
             * <p>The user access scope.</p>
             * 
             * <strong>example:</strong>
             * <p>ALL</p>
             */
            public Builder accessScope(String accessScope) {
                this.accessScope = accessScope;
                return this;
            }

            /**
             * <p>The NAS storage mount configuration. Currently, only the AgenticFS type is supported, which is used to mount file directories from access points to agent runtime instances. This is a list of AgenticFS directory mounts. The total number of AgenticFS and OSS mounts cannot exceed 10. If omitted or set to an empty array [] during creation, no mounts are configured. If omitted during an update, the existing mounts are retained. If set to an empty array [] during an update, the mounts are cleared. Null values are not accepted.</p>
             */
            public Builder agenticFsMounts(java.util.List<AgenticFsMounts> agenticFsMounts) {
                this.agenticFsMounts = agenticFsMounts;
                return this;
            }

            /**
             * <p>The context resource configuration.</p>
             */
            public Builder contextConfiguration(ContextConfiguration contextConfiguration) {
                this.contextConfiguration = contextConfiguration;
                return this;
            }

            /**
             * <p>The initial elastic policy for the default endpoint.</p>
             */
            public Builder defaultEndpointElasticityPolicy(DefaultEndpointElasticityPolicy defaultEndpointElasticityPolicy) {
                this.defaultEndpointElasticityPolicy = defaultEndpointElasticityPolicy;
                return this;
            }

            /**
             * <p>The description of the managed Harness agent.</p>
             * 
             * <strong>example:</strong>
             * <p>Agent for code review</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The environment configuration.</p>
             */
            public Builder environment(Environment environment) {
                this.environment = environment;
                return this;
            }

            /**
             * <p>The runtime framework object. If omitted, the default value is qwenpaw. Supported values are qwenpaw and qodercli. The type cannot be changed after creation.</p>
             */
            public Builder harness(Harness harness) {
                this.harness = harness;
                return this;
            }

            /**
             * <p>The optional human-in-the-loop (HITL) configurations. You can set <code>hitl.askUser.enabled</code> to specify whether to allow the agent to ask questions. Valid values: true and false. If <code>hitl</code> is omitted or set to null during creation, this configuration is not set and no default value is automatically populated.</p>
             */
            public Builder hitl(Hitl hitl) {
                this.hitl = hitl;
                return this;
            }

            /**
             * <p>The agent instruction, which is used to guide the behavior of the agent.</p>
             * 
             * <strong>example:</strong>
             * <p>You are a code review assistant</p>
             */
            public Builder instruction(String instruction) {
                this.instruction = instruction;
                return this;
            }

            /**
             * <p>The optional memory scope configurations (<code>memory.scope</code>). Supported modes include <code>none</code>, <code>agent_identity</code>, <code>appflow</code>, <code>custom</code>, and <code>custom_mapping</code>. For <code>custom_mapping</code>, JSONPath parameter mapping is supported in the <code>mapping</code> field, which consumes <code>agentId</code>, <code>userId</code>, and <code>teamId</code>. <code>sessionId</code> is a reserved field and is not consumed by the current runtime. If this parameter is omitted or set to null, the configuration is not set.</p>
             */
            public Builder memory(Memory memory) {
                this.memory = memory;
                return this;
            }

            /**
             * <p>The model configuration.</p>
             * <p>This parameter is required.</p>
             */
            public Builder model(Model model) {
                this.model = model;
                return this;
            }

            /**
             * <p>The name of the managed Harness agent.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>my-agent</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The runtime network configuration. If provided, you must include both accessInternet.enabled and accessVpc.enabled. Actual access is subject to workspace network restrictions.</p>
             */
            public Builder network(Network network) {
                this.network = network;
                return this;
            }

            /**
             * <p>The list of OSS directory mounts. The total number of items in this list and agenticFsMounts cannot exceed 10. During an update, this list is replaced entirely. Pass an empty array [] to clear the list.</p>
             */
            public Builder ossMounts(java.util.List<OssMounts> ossMounts) {
                this.ossMounts = ossMounts;
                return this;
            }

            /**
             * <p>The prompt variable declarations.</p>
             */
            public Builder promptVariables(java.util.List<PromptVariables> promptVariables) {
                this.promptVariables = promptVariables;
                return this;
            }

            /**
             * <p>The runtime configuration. You must provide both compute and sessionPolicy. Omitted fields in hpa use default values.</p>
             * <p>This parameter is required.</p>
             */
            public Builder runtime(Runtime runtime) {
                this.runtime = runtime;
                return this;
            }

            /**
             * <p>The list of skill configurations.</p>
             */
            public Builder skills(java.util.List<Skills> skills) {
                this.skills = skills;
                return this;
            }

            /**
             * <p>The list of sub-agent configurations.</p>
             */
            public Builder subAgents(java.util.List<SubAgents> subAgents) {
                this.subAgents = subAgents;
                return this;
            }

            /**
             * <p>The agent template configuration.</p>
             */
            public Builder template(Template template) {
                this.template = template;
                return this;
            }

            /**
             * <p>The list of tool configurations.</p>
             */
            public Builder tools(java.util.List<Tools> tools) {
                this.tools = tools;
                return this;
            }

            public CreateManagedAgentRequestBody build() {
                return new CreateManagedAgentRequestBody(this);
            } 

        } 

    }
}
