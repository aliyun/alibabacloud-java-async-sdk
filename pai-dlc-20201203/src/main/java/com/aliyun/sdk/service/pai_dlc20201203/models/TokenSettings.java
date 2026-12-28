// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link TokenSettings} extends {@link TeaModel}
 *
 * <p>TokenSettings</p>
 */
public class TokenSettings extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EnableCrossAccountAccess")
    private Boolean enableCrossAccountAccess;

    @com.aliyun.core.annotation.NameInMap("EnableLogDownloadJob")
    private Boolean enableLogDownloadJob;

    @com.aliyun.core.annotation.NameInMap("ShareType")
    private String shareType;

    private TokenSettings(Builder builder) {
        this.enableCrossAccountAccess = builder.enableCrossAccountAccess;
        this.enableLogDownloadJob = builder.enableLogDownloadJob;
        this.shareType = builder.shareType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TokenSettings create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return enableCrossAccountAccess
     */
    public Boolean getEnableCrossAccountAccess() {
        return this.enableCrossAccountAccess;
    }

    /**
     * @return enableLogDownloadJob
     */
    public Boolean getEnableLogDownloadJob() {
        return this.enableLogDownloadJob;
    }

    /**
     * @return shareType
     */
    public String getShareType() {
        return this.shareType;
    }

    public static final class Builder {
        private Boolean enableCrossAccountAccess; 
        private Boolean enableLogDownloadJob; 
        private String shareType; 

        private Builder() {
        } 

        private Builder(TokenSettings model) {
            this.enableCrossAccountAccess = model.enableCrossAccountAccess;
            this.enableLogDownloadJob = model.enableLogDownloadJob;
            this.shareType = model.shareType;
        } 

        /**
         * <p>Specifies whether to allow cross-account access by using a shared link.</p>
         */
        public Builder enableCrossAccountAccess(Boolean enableCrossAccountAccess) {
            this.enableCrossAccountAccess = enableCrossAccountAccess;
            return this;
        }

        /**
         * <p>Specifies whether to allow downloading task logs by using a shared link.</p>
         */
        public Builder enableLogDownloadJob(Boolean enableLogDownloadJob) {
            this.enableLogDownloadJob = enableLogDownloadJob;
            return this;
        }

        /**
         * <p>Specifies the purpose of the token. This parameter takes effect only when TargetType is set to tensorboard. Valid values:</p>
         * <ul>
         * <li>Share: Used to share TensorBoard task information. It allows querying TensorBoard task details but does not allow access to the TensorBoard page. This is the default value.</li>
         * <li>Access: Used to log on to and access the TensorBoard page. The token can be used for logon within 15 minutes after it is issued, and the access validity period is 24 hours after issuance.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Access</p>
         */
        public Builder shareType(String shareType) {
            this.shareType = shareType;
            return this;
        }

        public TokenSettings build() {
            return new TokenSettings(this);
        } 

    } 

}
