// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link ForceDeleteSourceRequest} extends {@link RequestModel}
 *
 * <p>ForceDeleteSourceRequest</p>
 */
public class ForceDeleteSourceRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("sourceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("confirmationToken")
    private String confirmationToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dryRun")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean dryRun;

    private ForceDeleteSourceRequest(Builder builder) {
        super(builder);
        this.sourceId = builder.sourceId;
        this.confirmationToken = builder.confirmationToken;
        this.dryRun = builder.dryRun;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ForceDeleteSourceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return sourceId
     */
    public String getSourceId() {
        return this.sourceId;
    }

    /**
     * @return confirmationToken
     */
    public String getConfirmationToken() {
        return this.confirmationToken;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public static final class Builder extends Request.Builder<ForceDeleteSourceRequest, Builder> {
        private String sourceId; 
        private String confirmationToken; 
        private Boolean dryRun; 

        private Builder() {
            super();
        } 

        private Builder(ForceDeleteSourceRequest request) {
            super(request);
            this.sourceId = request.sourceId;
            this.confirmationToken = request.confirmationToken;
            this.dryRun = request.dryRun;
        } 

        /**
         * <p>The ID of the ACK service source to preview or force delete.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>src-dc000000000000000001</p>
         */
        public Builder sourceId(String sourceId) {
            this.putPathParameter("sourceId", sourceId);
            this.sourceId = sourceId;
            return this;
        }

        /**
         * <p>The short-term confirmation token returned by the preview. This parameter is required when dryRun is set to false.</p>
         * 
         * <strong>example:</strong>
         * <p>Zm9yY2UgZGVsZXRlIGRvY3VtZW50YXRpb24gdG9rZW4</p>
         */
        public Builder confirmationToken(String confirmationToken) {
            this.putBodyParameter("confirmationToken", confirmationToken);
            this.confirmationToken = confirmationToken;
            return this;
        }

        /**
         * <p>Specifies whether to perform a dry run. Valid values:</p>
         * <ul>
         * <li>true: Preview only.</li>
         * <li>false: The user has verified and confirmed the deletion.</li>
         * </ul>
         * <p>This parameter is required.</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putBodyParameter("dryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        @Override
        public ForceDeleteSourceRequest build() {
            return new ForceDeleteSourceRequest(this);
        } 

    } 

}
