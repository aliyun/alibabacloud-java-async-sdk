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
 * {@link DeleteNotifyStrategyRequest} extends {@link RequestModel}
 *
 * <p>DeleteNotifyStrategyRequest</p>
 */
public class DeleteNotifyStrategyRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("notifyStrategyId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String notifyStrategyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private DeleteNotifyStrategyRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.notifyStrategyId = builder.notifyStrategyId;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteNotifyStrategyRequest create() {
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
     * @return notifyStrategyId
     */
    public String getNotifyStrategyId() {
        return this.notifyStrategyId;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<DeleteNotifyStrategyRequest, Builder> {
        private String regionId; 
        private String notifyStrategyId; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(DeleteNotifyStrategyRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.notifyStrategyId = request.notifyStrategyId;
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
         * <p>The ID of the notification policy to delete.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>5c3a1e8078364b4f9d11c9a2e041b782</p>
         */
        public Builder notifyStrategyId(String notifyStrategyId) {
            this.putPathParameter("notifyStrategyId", notifyStrategyId);
            this.notifyStrategyId = notifyStrategyId;
            return this;
        }

        /**
         * <p>The identifier of the workspace to which the notification policy to be deleted belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>test-workspace</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public DeleteNotifyStrategyRequest build() {
            return new DeleteNotifyStrategyRequest(this);
        } 

    } 

}
