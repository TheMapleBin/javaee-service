package com.tjb.tms.system.service;

import com.tjb.tms.common.PageQuery;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.system.entity.Site;

/**
 * @author tjb
 */
public interface SiteService {
    PageResult<Site> page(PageQuery query);
    void add(Site site);
    void update(Site site);
    void delete(Integer id);
}
