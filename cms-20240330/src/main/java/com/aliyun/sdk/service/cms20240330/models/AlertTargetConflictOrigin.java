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
         * <p>ISO 8601 格式，包含时区；不是同步完成时间，可为空。</p>
         */
        public Builder gmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }

        /**
         * <p>新检测原样保存并返回原点业务标识，不脱敏，不返回物理行 ID。</p>
         */
        public Builder identifier(String identifier) {
            this.identifier = identifier;
            return this;
        }

        /**
         * <p>新检测原样保存并返回原点名称，不脱敏；按纯文本展示。</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>独立对象或派生对象的原点类型，例如 DIRECT_WEBHOOK、CONTACT_CALLBACK。</p>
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
