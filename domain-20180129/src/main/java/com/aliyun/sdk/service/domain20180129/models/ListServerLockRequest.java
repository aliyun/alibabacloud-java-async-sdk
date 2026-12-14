// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.domain20180129.models;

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
 * {@link ListServerLockRequest} extends {@link RequestModel}
 *
 * <p>ListServerLockRequest</p>
 */
public class ListServerLockRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BeginStartDate")
    private Long beginStartDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DomainName")
    private String domainName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndExpireDate")
    private Long endExpireDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndStartDate")
    private Long endStartDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LockProductId")
    private String lockProductId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderBy")
    private String orderBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderByType")
    private String orderByType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNum")
    private Integer pageNum;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerLockStatus")
    private Integer serverLockStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartExpireDate")
    private Long startExpireDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserClientIp")
    private String userClientIp;

    private ListServerLockRequest(Builder builder) {
        super(builder);
        this.beginStartDate = builder.beginStartDate;
        this.domainName = builder.domainName;
        this.endExpireDate = builder.endExpireDate;
        this.endStartDate = builder.endStartDate;
        this.lang = builder.lang;
        this.lockProductId = builder.lockProductId;
        this.orderBy = builder.orderBy;
        this.orderByType = builder.orderByType;
        this.pageNum = builder.pageNum;
        this.pageSize = builder.pageSize;
        this.serverLockStatus = builder.serverLockStatus;
        this.startExpireDate = builder.startExpireDate;
        this.userClientIp = builder.userClientIp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListServerLockRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return beginStartDate
     */
    public Long getBeginStartDate() {
        return this.beginStartDate;
    }

    /**
     * @return domainName
     */
    public String getDomainName() {
        return this.domainName;
    }

    /**
     * @return endExpireDate
     */
    public Long getEndExpireDate() {
        return this.endExpireDate;
    }

    /**
     * @return endStartDate
     */
    public Long getEndStartDate() {
        return this.endStartDate;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return lockProductId
     */
    public String getLockProductId() {
        return this.lockProductId;
    }

    /**
     * @return orderBy
     */
    public String getOrderBy() {
        return this.orderBy;
    }

    /**
     * @return orderByType
     */
    public String getOrderByType() {
        return this.orderByType;
    }

    /**
     * @return pageNum
     */
    public Integer getPageNum() {
        return this.pageNum;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return serverLockStatus
     */
    public Integer getServerLockStatus() {
        return this.serverLockStatus;
    }

    /**
     * @return startExpireDate
     */
    public Long getStartExpireDate() {
        return this.startExpireDate;
    }

    /**
     * @return userClientIp
     */
    public String getUserClientIp() {
        return this.userClientIp;
    }

    public static final class Builder extends Request.Builder<ListServerLockRequest, Builder> {
        private Long beginStartDate; 
        private String domainName; 
        private Long endExpireDate; 
        private Long endStartDate; 
        private String lang; 
        private String lockProductId; 
        private String orderBy; 
        private String orderByType; 
        private Integer pageNum; 
        private Integer pageSize; 
        private Integer serverLockStatus; 
        private Long startExpireDate; 
        private String userClientIp; 

        private Builder() {
            super();
        } 

        private Builder(ListServerLockRequest request) {
            super(request);
            this.beginStartDate = request.beginStartDate;
            this.domainName = request.domainName;
            this.endExpireDate = request.endExpireDate;
            this.endStartDate = request.endStartDate;
            this.lang = request.lang;
            this.lockProductId = request.lockProductId;
            this.orderBy = request.orderBy;
            this.orderByType = request.orderByType;
            this.pageNum = request.pageNum;
            this.pageSize = request.pageSize;
            this.serverLockStatus = request.serverLockStatus;
            this.startExpireDate = request.startExpireDate;
            this.userClientIp = request.userClientIp;
        } 

        /**
         * <p>The start time for the query. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1594373856000</p>
         */
        public Builder beginStartDate(Long beginStartDate) {
            this.putQueryParameter("BeginStartDate", beginStartDate);
            this.beginStartDate = beginStartDate;
            return this;
        }

        /**
         * <p>The domain name to query.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder domainName(String domainName) {
            this.putQueryParameter("DomainName", domainName);
            this.domainName = domainName;
            return this;
        }

        /**
         * <p>The end of the expiration time range. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1625909856000</p>
         */
        public Builder endExpireDate(Long endExpireDate) {
            this.putQueryParameter("EndExpireDate", endExpireDate);
            this.endExpireDate = endExpireDate;
            return this;
        }

        /**
         * <p>The end time for the query. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1625909856000</p>
         */
        public Builder endStartDate(Long endStartDate) {
            this.putQueryParameter("EndStartDate", endStartDate);
            this.endStartDate = endStartDate;
            return this;
        }

        /**
         * <p>The language of the error message returned by the API. Valid values:</p>
         * <ul>
         * <li>zh: Chinese.</li>
         * <li>en: English.</li>
         * </ul>
         * <p>Default value: en.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The ID of the lock product.</p>
         * 
         * <strong>example:</strong>
         * <p>1807**</p>
         */
        public Builder lockProductId(String lockProductId) {
            this.putQueryParameter("LockProductId", lockProductId);
            this.lockProductId = lockProductId;
            return this;
        }

        /**
         * <p>The field by which to sort the results.</p>
         * 
         * <strong>example:</strong>
         * <p>EXPIRE_DATE</p>
         */
        public Builder orderBy(String orderBy) {
            this.putQueryParameter("OrderBy", orderBy);
            this.orderBy = orderBy;
            return this;
        }

        /**
         * <p>The sort order for business content, such as registration time or expiration time. Valid values: ASC: ascending order. DESC: descending order. Default value: DESC.</p>
         * 
         * <strong>example:</strong>
         * <p>DESC</p>
         */
        public Builder orderByType(String orderByType) {
            this.putQueryParameter("OrderByType", orderByType);
            this.orderByType = orderByType;
            return this;
        }

        /**
         * <p>The page number of the domain name list.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNum(Integer pageNum) {
            this.putQueryParameter("PageNum", pageNum);
            this.pageNum = pageNum;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The registry lock status. Valid values:</p>
         * <ul>
         * <li>1: Not enabled.</li>
         * <li>2: Enabled.</li>
         * <li>3: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder serverLockStatus(Integer serverLockStatus) {
            this.putQueryParameter("ServerLockStatus", serverLockStatus);
            this.serverLockStatus = serverLockStatus;
            return this;
        }

        /**
         * <p>The start of the expiration time range. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1594373856000</p>
         */
        public Builder startExpireDate(Long startExpireDate) {
            this.putQueryParameter("StartExpireDate", startExpireDate);
            this.startExpireDate = startExpireDate;
            return this;
        }

        /**
         * <p>The IP address of the user. You can set this parameter to <strong>127.0.0.1</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.0.1</p>
         */
        public Builder userClientIp(String userClientIp) {
            this.putQueryParameter("UserClientIp", userClientIp);
            this.userClientIp = userClientIp;
            return this;
        }

        @Override
        public ListServerLockRequest build() {
            return new ListServerLockRequest(this);
        } 

    } 

}
