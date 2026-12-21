// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link SetSuccessTaskInstancesRequest} extends {@link RequestModel}
 *
 * <p>SetSuccessTaskInstancesRequest</p>
 */
public class SetSuccessTaskInstancesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Comment")
    private String comment;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Ids")
    private java.util.List<Long> ids;

    private SetSuccessTaskInstancesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.comment = builder.comment;
        this.ids = builder.ids;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetSuccessTaskInstancesRequest create() {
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
     * @return comment
     */
    public String getComment() {
        return this.comment;
    }

    /**
     * @return ids
     */
    public java.util.List<Long> getIds() {
        return this.ids;
    }

    public static final class Builder extends Request.Builder<SetSuccessTaskInstancesRequest, Builder> {
        private String regionId; 
        private String comment; 
        private java.util.List<Long> ids; 

        private Builder() {
            super();
        } 

        private Builder(SetSuccessTaskInstancesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.comment = request.comment;
            this.ids = request.ids;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The comment.</p>
         * 
         * <strong>example:</strong>
         * <p>this is a comment</p>
         */
        public Builder comment(String comment) {
            this.putBodyParameter("Comment", comment);
            this.comment = comment;
            return this;
        }

        /**
         * <p>The list of task instance IDs to be marked as successful. You can specify up to 100 IDs at a time. You can obtain the IDs from the <code>PagingInfo.TaskInstances[].Id</code> field in the response to the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListTaskInstances">ListTaskInstances</a> operation.</p>
         */
        public Builder ids(java.util.List<Long> ids) {
            String idsShrink = shrink(ids, "Ids", "json");
            this.putBodyParameter("Ids", idsShrink);
            this.ids = ids;
            return this;
        }

        @Override
        public SetSuccessTaskInstancesRequest build() {
            return new SetSuccessTaskInstancesRequest(this);
        } 

    } 

}
