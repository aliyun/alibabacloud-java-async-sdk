// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link ComparePipelineVersionsRequest} extends {@link RequestModel}
 *
 * <p>ComparePipelineVersionsRequest</p>
 */
public class ComparePipelineVersionsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CompareCommand")
    @com.aliyun.core.annotation.Validation(required = true)
    private CompareCommand compareCommand;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Context")
    @com.aliyun.core.annotation.Validation(required = true)
    private Context context;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    private ComparePipelineVersionsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.compareCommand = builder.compareCommand;
        this.context = builder.context;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ComparePipelineVersionsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return compareCommand
     */
    public CompareCommand getCompareCommand() {
        return this.compareCommand;
    }

    /**
     * @return context
     */
    public Context getContext() {
        return this.context;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    public static final class Builder extends Request.Builder<ComparePipelineVersionsRequest, Builder> {
        private String regionId; 
        private CompareCommand compareCommand; 
        private Context context; 
        private Long opTenantId; 
        private String opUserId; 

        private Builder() {
            super();
        } 

        private Builder(ComparePipelineVersionsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.compareCommand = request.compareCommand;
            this.context = request.context;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Specifies the pipeline and version numbers to be compared. If only PipelineId is provided, the current draft and the online version are compared.</p>
         * <p>This parameter is required.</p>
         */
        public Builder compareCommand(CompareCommand compareCommand) {
            String compareCommandShrink = shrink(compareCommand, "CompareCommand", "json");
            this.putBodyParameter("CompareCommand", compareCommandShrink);
            this.compareCommand = compareCommand;
            return this;
        }

        /**
         * <p>The request context information.</p>
         * <p>This parameter is required.</p>
         */
        public Builder context(Context context) {
            String contextShrink = shrink(context, "Context", "json");
            this.putBodyParameter("Context", contextShrink);
            this.context = context;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The operator user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        @Override
        public ComparePipelineVersionsRequest build() {
            return new ComparePipelineVersionsRequest(this);
        } 

    } 

    /**
     * 
     * {@link ComparePipelineVersionsRequest} extends {@link TeaModel}
     *
     * <p>ComparePipelineVersionsRequest</p>
     */
    public static class CompareCommand extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("LeftVersion")
        private Integer leftVersion;

        @com.aliyun.core.annotation.NameInMap("PipelineId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long pipelineId;

        @com.aliyun.core.annotation.NameInMap("RightVersion")
        private Integer rightVersion;

        private CompareCommand(Builder builder) {
            this.leftVersion = builder.leftVersion;
            this.pipelineId = builder.pipelineId;
            this.rightVersion = builder.rightVersion;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CompareCommand create() {
            return builder().build();
        }

        /**
         * @return leftVersion
         */
        public Integer getLeftVersion() {
            return this.leftVersion;
        }

        /**
         * @return pipelineId
         */
        public Long getPipelineId() {
            return this.pipelineId;
        }

        /**
         * @return rightVersion
         */
        public Integer getRightVersion() {
            return this.rightVersion;
        }

        public static final class Builder {
            private Integer leftVersion; 
            private Long pipelineId; 
            private Integer rightVersion; 

            private Builder() {
            } 

            private Builder(CompareCommand model) {
                this.leftVersion = model.leftVersion;
                this.pipelineId = model.pipelineId;
                this.rightVersion = model.rightVersion;
            } 

            /**
             * <p>The left commit version number, which is obtained from the Version parameter of ListPipelineVersions. If this parameter is omitted, the current draft is used.</p>
             * 
             * <strong>example:</strong>
             * <p>7</p>
             */
            public Builder leftVersion(Integer leftVersion) {
                this.leftVersion = leftVersion;
                return this;
            }

            /**
             * <p>The pipeline ID of the task.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder pipelineId(Long pipelineId) {
                this.pipelineId = pipelineId;
                return this;
            }

            /**
             * <p>The right commit version number. If this parameter is omitted, the latest submitted version is used for BASIC projects, and the latest published version is used for dual-environment projects. Specify this parameter when no online version is available.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder rightVersion(Integer rightVersion) {
                this.rightVersion = rightVersion;
                return this;
            }

            public CompareCommand build() {
                return new CompareCommand(this);
            } 

        } 

    }
    /**
     * 
     * {@link ComparePipelineVersionsRequest} extends {@link TeaModel}
     *
     * <p>ComparePipelineVersionsRequest</p>
     */
    public static class Context extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Env")
        @com.aliyun.core.annotation.Validation(required = true)
        private String env;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long projectId;

        private Context(Builder builder) {
            this.env = builder.env;
            this.projectId = builder.projectId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Context create() {
            return builder().build();
        }

        /**
         * @return env
         */
        public String getEnv() {
            return this.env;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        public static final class Builder {
            private String env; 
            private Long projectId; 

            private Builder() {
            } 

            private Builder(Context model) {
                this.env = model.env;
                this.projectId = model.projectId;
            } 

            /**
             * <p>The current operation environment. DEV indicates the development environment, and PROD indicates the production environment.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>DEV</p>
             */
            public Builder env(String env) {
                this.env = env;
                return this;
            }

            /**
             * <p>The ID of the project to which the task to be operated belongs. Workflows support only BASIC projects.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            public Context build() {
                return new Context(this);
            } 

        } 

    }
}
