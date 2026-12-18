// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nas20170626.models;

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
 * {@link DeleteLifecycleRetrieveJobRequest} extends {@link RequestModel}
 *
 * <p>DeleteLifecycleRetrieveJobRequest</p>
 */
public class DeleteLifecycleRetrieveJobRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileSystemId")
    private String fileSystemId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobId;

    private DeleteLifecycleRetrieveJobRequest(Builder builder) {
        super(builder);
        this.fileSystemId = builder.fileSystemId;
        this.jobId = builder.jobId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteLifecycleRetrieveJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fileSystemId
     */
    public String getFileSystemId() {
        return this.fileSystemId;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    public static final class Builder extends Request.Builder<DeleteLifecycleRetrieveJobRequest, Builder> {
        private String fileSystemId; 
        private String jobId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteLifecycleRetrieveJobRequest request) {
            super(request);
            this.fileSystemId = request.fileSystemId;
            this.jobId = request.jobId;
        } 

        /**
         * <p>The ID of the file system.</p>
         * 
         * <strong>example:</strong>
         * <p>bmcpfs-02001ux5qhk6x****</p>
         */
        public Builder fileSystemId(String fileSystemId) {
            this.putQueryParameter("FileSystemId", fileSystemId);
            this.fileSystemId = fileSystemId;
            return this;
        }

        /**
         * <p>The ID of the data retrieval task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>lrj-nfstest-ia-160****853-hshvw</p>
         */
        public Builder jobId(String jobId) {
            this.putQueryParameter("JobId", jobId);
            this.jobId = jobId;
            return this;
        }

        @Override
        public DeleteLifecycleRetrieveJobRequest build() {
            return new DeleteLifecycleRetrieveJobRequest(this);
        } 

    } 

}
