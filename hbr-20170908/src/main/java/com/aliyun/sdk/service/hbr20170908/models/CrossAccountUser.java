// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908.models;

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
 * {@link CrossAccountUser} extends {@link TeaModel}
 *
 * <p>CrossAccountUser</p>
 */
public class CrossAccountUser extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CrossAccountRoleName")
    private String crossAccountRoleName;

    @com.aliyun.core.annotation.NameInMap("CrossAccountType")
    private String crossAccountType;

    @com.aliyun.core.annotation.NameInMap("CrossAccountUserId")
    private Long crossAccountUserId;

    private CrossAccountUser(Builder builder) {
        this.crossAccountRoleName = builder.crossAccountRoleName;
        this.crossAccountType = builder.crossAccountType;
        this.crossAccountUserId = builder.crossAccountUserId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CrossAccountUser create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return crossAccountRoleName
     */
    public String getCrossAccountRoleName() {
        return this.crossAccountRoleName;
    }

    /**
     * @return crossAccountType
     */
    public String getCrossAccountType() {
        return this.crossAccountType;
    }

    /**
     * @return crossAccountUserId
     */
    public Long getCrossAccountUserId() {
        return this.crossAccountUserId;
    }

    public static final class Builder {
        private String crossAccountRoleName; 
        private String crossAccountType; 
        private Long crossAccountUserId; 

        private Builder() {
        } 

        private Builder(CrossAccountUser model) {
            this.crossAccountRoleName = model.crossAccountRoleName;
            this.crossAccountType = model.crossAccountType;
            this.crossAccountUserId = model.crossAccountUserId;
        } 

        /**
         * <p>The name of the RAM role created in the resource account to be backed up.</p>
         * 
         * <strong>example:</strong>
         * <p>hbrcrossrole</p>
         */
        public Builder crossAccountRoleName(String crossAccountRoleName) {
            this.crossAccountRoleName = crossAccountRoleName;
            return this;
        }

        /**
         * <p>The account association type used to distinguish between the current account and the cross-account.</p>
         * 
         * <strong>example:</strong>
         * <p>CROSS_ACCOUNT_BY_RD</p>
         */
        public Builder crossAccountType(String crossAccountType) {
            this.crossAccountType = crossAccountType;
            return this;
        }

        /**
         * <p>The Alibaba Cloud account ID of the resource account to be backed up.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder crossAccountUserId(Long crossAccountUserId) {
            this.crossAccountUserId = crossAccountUserId;
            return this;
        }

        public CrossAccountUser build() {
            return new CrossAccountUser(this);
        } 

    } 

}
