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
 * {@link UpdateTransformerSortIdRequest} extends {@link RequestModel}
 *
 * <p>UpdateTransformerSortIdRequest</p>
 */
public class UpdateTransformerSortIdRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("transformerId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String transformerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sortId")
    private Integer sortId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private UpdateTransformerSortIdRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.transformerId = builder.transformerId;
        this.sortId = builder.sortId;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateTransformerSortIdRequest create() {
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
     * @return transformerId
     */
    public String getTransformerId() {
        return this.transformerId;
    }

    /**
     * @return sortId
     */
    public Integer getSortId() {
        return this.sortId;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<UpdateTransformerSortIdRequest, Builder> {
        private String regionId; 
        private String transformerId; 
        private Integer sortId; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(UpdateTransformerSortIdRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.transformerId = request.transformerId;
            this.sortId = request.sortId;
            this.workspace = request.workspace;
        } 

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the event processing flow.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1123123123123</p>
         */
        public Builder transformerId(String transformerId) {
            this.putPathParameter("transformerId", transformerId);
            this.transformerId = transformerId;
            return this;
        }

        /**
         * <p>The execution sort order.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder sortId(Integer sortId) {
            this.putQueryParameter("sortId", sortId);
            this.sortId = sortId;
            return this;
        }

        /**
         * <p>The name of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace-test</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public UpdateTransformerSortIdRequest build() {
            return new UpdateTransformerSortIdRequest(this);
        } 

    } 

}
