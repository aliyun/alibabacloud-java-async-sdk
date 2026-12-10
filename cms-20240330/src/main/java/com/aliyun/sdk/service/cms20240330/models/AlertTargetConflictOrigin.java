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
 * {@link AlertTargetConflictOrigin} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictOrigin</p>
 */
public class AlertTargetConflictOrigin extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("gmtModified")
    private String gmtModified;

    @com.aliyun.core.annotation.NameInMap("identifier")
    private String identifier;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("originKind")
    private String originKind;

    private AlertTargetConflictOrigin(Builder builder) {
        this.gmtModified = builder.gmtModified;
        this.identifier = builder.identifier;
        this.name = builder.name;
        this.originKind = builder.originKind;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictOrigin create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return gmtModified
     */
    public String getGmtModified() {
        return this.gmtModified;
    }

    /**
     * @return identifier
     */
    public String getIdentifier() {
        return this.identifier;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return originKind
     */
    public String getOriginKind() {
        return this.originKind;
    }

    public static final class Builder {
        private String gmtModified; 
        private String identifier; 
        private String name; 
        private String originKind; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictOrigin model) {
            this.gmtModified = model.gmtModified;
            this.identifier = model.identifier;
            this.name = model.name;
            this.originKind = model.originKind;
        } 

        /**
         * <p>The modification time in ISO 8601 format, including the time zone. This is not the synchronization completion time and can be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T17:00:02+08:00</p>
         */
        public Builder gmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }

        /**
         * <p>The original business identifier of the origin, which is saved and returned as-is for newly detected objects without masking. The physical row ID is not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>cms-contact-1001</p>
         */
        public Builder identifier(String identifier) {
            this.identifier = identifier;
            return this;
        }

        /**
         * <p>The original name of the origin, which is saved and returned as-is for newly detected objects without masking and displayed as plain text.</p>
         * 
         * <strong>example:</strong>
         * <p>On-call contact</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The origin type of the independent or derived object, such as DIRECT_WEBHOOK or CONTACT_CALLBACK.</p>
         * 
         * <strong>example:</strong>
         * <p>CMS_CONTACT</p>
         */
        public Builder originKind(String originKind) {
            this.originKind = originKind;
            return this;
        }

        public AlertTargetConflictOrigin build() {
            return new AlertTargetConflictOrigin(this);
        } 

    } 

}
