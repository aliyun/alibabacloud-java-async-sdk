// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sophonsoar20220728.models;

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
 * {@link DescribeProcessStatisticsRequest} extends {@link RequestModel}
 *
 * <p>DescribeProcessStatisticsRequest</p>
 */
public class DescribeProcessStatisticsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProcessActionEnd")
    private Long processActionEnd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProcessActionStart")
    private Long processActionStart;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RoleFor")
    private String roleFor;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RoleType")
    private String roleType;

    private DescribeProcessStatisticsRequest(Builder builder) {
        super(builder);
        this.lang = builder.lang;
        this.processActionEnd = builder.processActionEnd;
        this.processActionStart = builder.processActionStart;
        this.roleFor = builder.roleFor;
        this.roleType = builder.roleType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeProcessStatisticsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return processActionEnd
     */
    public Long getProcessActionEnd() {
        return this.processActionEnd;
    }

    /**
     * @return processActionStart
     */
    public Long getProcessActionStart() {
        return this.processActionStart;
    }

    /**
     * @return roleFor
     */
    public String getRoleFor() {
        return this.roleFor;
    }

    /**
     * @return roleType
     */
    public String getRoleType() {
        return this.roleType;
    }

    public static final class Builder extends Request.Builder<DescribeProcessStatisticsRequest, Builder> {
        private String lang; 
        private Long processActionEnd; 
        private Long processActionStart; 
        private String roleFor; 
        private String roleType; 

        private Builder() {
            super();
        } 

        private Builder(DescribeProcessStatisticsRequest request) {
            super(request);
            this.lang = request.lang;
            this.processActionEnd = request.processActionEnd;
            this.processActionStart = request.processActionStart;
            this.roleFor = request.roleFor;
            this.roleType = request.roleType;
        } 

        /**
         * <p>The language of the response message. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong> (default): Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The end time for querying disposal tasks. Format: a 13-digit timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>17561XXX77435</p>
         */
        public Builder processActionEnd(Long processActionEnd) {
            this.putQueryParameter("ProcessActionEnd", processActionEnd);
            this.processActionEnd = processActionEnd;
            return this;
        }

        /**
         * <p>The start time for querying disposal tasks. Format: a 13-digit timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>17000XXX83572</p>
         */
        public Builder processActionStart(Long processActionStart) {
            this.putQueryParameter("ProcessActionStart", processActionStart);
            this.processActionStart = processActionStart;
            return this;
        }

        /**
         * <p>The user ID used when an administrator switches to the perspective of another member.</p>
         * 
         * <strong>example:</strong>
         * <p>1709821xxxxx3093</p>
         */
        public Builder roleFor(String roleFor) {
            this.putQueryParameter("RoleFor", roleFor);
            this.roleFor = roleFor;
            return this;
        }

        /**
         * <p>The view type. Valid values:</p>
         * <ul>
         * <li>0 (default): the view of the current Alibaba Cloud account.</li>
         * <li>1: the view of all accounts within the enterprise.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder roleType(String roleType) {
            this.putQueryParameter("RoleType", roleType);
            this.roleType = roleType;
            return this;
        }

        @Override
        public DescribeProcessStatisticsRequest build() {
            return new DescribeProcessStatisticsRequest(this);
        } 

    } 

}
