// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link CreateRdDefaultSyncListRequest} extends {@link RequestModel}
 *
 * <p>CreateRdDefaultSyncListRequest</p>
 */
public class CreateRdDefaultSyncListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FolderIds")
    private String folderIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private CreateRdDefaultSyncListRequest(Builder builder) {
        super(builder);
        this.folderIds = builder.folderIds;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateRdDefaultSyncListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return folderIds
     */
    public String getFolderIds() {
        return this.folderIds;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<CreateRdDefaultSyncListRequest, Builder> {
        private String folderIds; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(CreateRdDefaultSyncListRequest request) {
            super(request);
            this.folderIds = request.folderIds;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The IDs of the folders in the resource directory.</p>
         * <blockquote>
         * <p>You can call the <a href="~~GetRdTree~~">GetRdTree</a> operation to obtain the folder IDs. Separate multiple folder IDs with commas (,). If you do not specify this parameter, the existing configuration list is cleared.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>fd-BwoXuf****,fd-CFamY7****</p>
         */
        public Builder folderIds(String folderIds) {
            this.putQueryParameter("FolderIds", folderIds);
            this.folderIds = folderIds;
            return this;
        }

        /**
         * ResourceDirectoryAccountId.
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        @Override
        public CreateRdDefaultSyncListRequest build() {
            return new CreateRdDefaultSyncListRequest(this);
        } 

    } 

}
