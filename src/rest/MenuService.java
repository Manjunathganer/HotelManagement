package rest;

import java.util.*;

public class MenuService {

    private List<Menu> menuList = new ArrayList<>();
    private Set<String> categories = new HashSet<>();

    public void addMenu(Menu menu) {
        for (Menu m : menuList) {
            if (m.getId() == menu.getId()) {
                throw new DuplicateEntryException("Menu ID already exists");
            }
        }
        menuList.add(menu);
        categories.add(menu.getCategory());
    }

    public void viewMenus() {
        if (menuList.isEmpty()) {
            System.out.println("No menu items available");
            return;
        }
        menuList.forEach(System.out::println);
    }

    public void updateMenu(int id, double newPrice) {
        Menu menu = getMenuById(id);
        menu.setPrice(newPrice);
    }

    public void deleteMenu(int id) {
        Menu menu = getMenuById(id);
        menuList.remove(menu);
    }

    private Menu getMenuById(int id) {
        return menuList.stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Menu not found"));
    }
}
