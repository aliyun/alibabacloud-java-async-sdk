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
 * {@link CreateKgWorkspaceRequest} extends {@link RequestModel}
 *
 * <p>CreateKgWorkspaceRequest</p>
 */
public class CreateKgWorkspaceRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CreateCommand")
    @com.aliyun.core.annotation.Validation(required = true)
    private CreateCommand createCommand;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    private CreateKgWorkspaceRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.createCommand = builder.createCommand;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateKgWorkspaceRequest create() {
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
     * @return createCommand
     */
    public CreateCommand getCreateCommand() {
        return this.createCommand;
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

    public static final class Builder extends Request.Builder<CreateKgWorkspaceRequest, Builder> {
        private String regionId; 
        private CreateCommand createCommand; 
        private Long opTenantId; 
        private String opUserId; 

        private Builder() {
            super();
        } 

        private Builder(CreateKgWorkspaceRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.createCommand = request.createCommand;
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
         * <p>The request to create a knowledge graph workspace.</p>
         * <p>This parameter is required.</p>
         */
        public Builder createCommand(CreateCommand createCommand) {
            String createCommandShrink = shrink(createCommand, "CreateCommand", "json");
            this.putBodyParameter("CreateCommand", createCommandShrink);
            this.createCommand = createCommand;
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
        public CreateKgWorkspaceRequest build() {
            return new CreateKgWorkspaceRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateKgWorkspaceRequest} extends {@link TeaModel}
     *
     * <p>CreateKgWorkspaceRequest</p>
     */
    public static class RefEmbeddingLlm extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Dimensions")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer dimensions;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("ProviderId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long providerId;

        private RefEmbeddingLlm(Builder builder) {
            this.dimensions = builder.dimensions;
            this.modelId = builder.modelId;
            this.providerId = builder.providerId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RefEmbeddingLlm create() {
            return builder().build();
        }

        /**
         * @return dimensions
         */
        public Integer getDimensions() {
            return this.dimensions;
        }

        /**
         * @return modelId
         */
        public Long getModelId() {
            return this.modelId;
        }

        /**
         * @return providerId
         */
        public Long getProviderId() {
            return this.providerId;
        }

        public static final class Builder {
            private Integer dimensions; 
            private Long modelId; 
            private Long providerId; 

            private Builder() {
            } 

            private Builder(RefEmbeddingLlm model) {
                this.dimensions = model.dimensions;
                this.modelId = model.modelId;
                this.providerId = model.providerId;
            } 

            /**
             * <p>The vector dimensions of the embedding model.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder dimensions(Integer dimensions) {
                this.dimensions = dimensions;
                return this;
            }

            /**
             * <p>The ID of the model.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2001</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The ID of the provider.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1001</p>
             */
            public Builder providerId(Long providerId) {
                this.providerId = providerId;
                return this;
            }

            public RefEmbeddingLlm build() {
                return new RefEmbeddingLlm(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateKgWorkspaceRequest} extends {@link TeaModel}
     *
     * <p>CreateKgWorkspaceRequest</p>
     */
    public static class CreateCommand extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DbName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String dbName;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DsId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String dsId;

        @com.aliyun.core.annotation.NameInMap("DsType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String dsType;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("RefEmbeddingLlm")
        @com.aliyun.core.annotation.Validation(required = true)
        private RefEmbeddingLlm refEmbeddingLlm;

        private CreateCommand(Builder builder) {
            this.dbName = builder.dbName;
            this.description = builder.description;
            this.dsId = builder.dsId;
            this.dsType = builder.dsType;
            this.name = builder.name;
            this.refEmbeddingLlm = builder.refEmbeddingLlm;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreateCommand create() {
            return builder().build();
        }

        /**
         * @return dbName
         */
        public String getDbName() {
            return this.dbName;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return dsId
         */
        public String getDsId() {
            return this.dsId;
        }

        /**
         * @return dsType
         */
        public String getDsType() {
            return this.dsType;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return refEmbeddingLlm
         */
        public RefEmbeddingLlm getRefEmbeddingLlm() {
            return this.refEmbeddingLlm;
        }

        public static final class Builder {
            private String dbName; 
            private String description; 
            private String dsId; 
            private String dsType; 
            private String name; 
            private RefEmbeddingLlm refEmbeddingLlm; 

            private Builder() {
            } 

            private Builder(CreateCommand model) {
                this.dbName = model.dbName;
                this.description = model.description;
                this.dsId = model.dsId;
                this.dsType = model.dsType;
                this.name = model.name;
                this.refEmbeddingLlm = model.refEmbeddingLlm;
            } 

            /**
             * <p>The database name of the referenced graph engine data source.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>neo4j</p>
             */
            public Builder dbName(String dbName) {
                this.dbName = dbName;
                return this;
            }

            /**
             * <p>The description of the knowledge graph workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>Enterprise business relationship knowledge graph workspace</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the referenced graph engine data source.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>7011001</p>
             */
            public Builder dsId(String dsId) {
                this.dsId = dsId;
                return this;
            }

            /**
             * <p>The type of the referenced graph engine data source. Valid values: NEO4J and LINDORM.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>NEO4J</p>
             */
            public Builder dsType(String dsType) {
                this.dsType = dsType;
                return this;
            }

            /**
             * <p>The name of the knowledge graph workspace.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Enterprise knowledge graph</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The referenced embedding model. If this parameter is not specified, no embedding model is configured for the workspace.</p>
             * <p>This parameter is required.</p>
             */
            public Builder refEmbeddingLlm(RefEmbeddingLlm refEmbeddingLlm) {
                this.refEmbeddingLlm = refEmbeddingLlm;
                return this;
            }

            public CreateCommand build() {
                return new CreateCommand(this);
            } 

        } 

    }
}
